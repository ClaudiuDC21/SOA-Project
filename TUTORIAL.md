# Tutorial: Introduction to Event Streaming with Kafka for Microservices

---

## 1. What is Event Streaming and Why Do We Need It?

When building modern applications using **Microservices**, one of the biggest challenges is communication. How do we make Service A send data to Service B?

### The Problem: Synchronous Communication (HTTP/REST)
The classic approach is for Service A to call Service B directly via an HTTP request (like a phone call).
* **Downside:** If Service B is offline, busy, or slow, Service A has to wait, gets blocked, or crashes. This creates **Tight Coupling**.

### The Solution: Asynchronous Communication (Event Streaming)
Instead of calling directly, Service A sends a "message" (an event) to an intermediary (Broker) and immediately moves on with its work. Service B picks up the message whenever it is ready.
* **Benefit:** Service A works perfectly even if Service B is completely dead. This is called **Loose Coupling**.

In this tutorial, we will implement this using **Apache Kafka**, the industry-standard platform for event streaming.

---

## 2. Key Kafka Concepts (The "Postal Service" Analogy)

To understand Kafka, imagine a very fast **Postal Service**:

1.  **Producer (The Sender):** The application that sends the message (In our case: `User Service`).
2.  **Consumer (The Receiver):** The application that reads the message (In our case: `Host Service`).
3.  **Topic (The Mailbox):** A specific category where messages are stored (e.g., `user-topic`).
4.  **Broker:** The Kafka server that manages and stores all these messages.

---

## 3. The Implemented Scenario

In our **Car Rental System**, we implemented the following flow:

1.  A new user registers an account (`User Service`).
2.  We want the system to automatically prepare a "Host Profile" or perform audit logging in a different system (`Host Service`).

* **Without Kafka:** The `User Service` would have to wait for the `Host Service` to finish processing.
* **With Kafka:** The `User Service` says "Hey, a new user registered!" and immediately responds "Success" to the client. The `Host Service` picks up the information in the background.

---

## 4. Step 1: The Infrastructure (Docker Compose)

Kafka is a complex distributed system, but with Docker, we can run it easily. We need **Zookeeper** (to manage the cluster) and the **Kafka Broker**.

Here is the configuration used in `docker-compose.yml`:

```yaml
services:
  zookeeper:
    image: confluentinc/cp-zookeeper:7.5.0
    environment:
      ZOOKEEPER_CLIENT_PORT: 2181

  kafka:
    image: confluentinc/cp-kafka:7.5.0
    depends_on:
      - zookeeper
    ports:
      - "29092:29092" # External port for debugging/Postman
    environment:
      KAFKA_ZOOKEEPER_CONNECT: zookeeper:2181
      # CRITICAL CONFIGURATION: Separating internal (Docker) vs external (Localhost) traffic
      KAFKA_LISTENERS: INTERNAL://0.0.0.0:9092,EXTERNAL://0.0.0.0:29092
      KAFKA_ADVERTISED_LISTENERS: INTERNAL://soa-kafka-1:9092,EXTERNAL://localhost:29092
      KAFKA_LISTENER_SECURITY_PROTOCOL_MAP: INTERNAL:PLAINTEXT,EXTERNAL:PLAINTEXT
      KAFKA_INTER_BROKER_LISTENER_NAME: INTERNAL
```

> **Technical Insight:** The `KAFKA_ADVERTISED_LISTENERS` setting is crucial. It tells Kafka to advertise address `soa-kafka-1:9092` to other containers (internal) and `localhost:29092` to the developer's machine (external). Without this, connection errors occur.

---

## 4. Step 2: The Producer (User Service)

In the Spring Boot `User Service`, we integrated the `spring-kafka` library.

### The Wrapper Component
We created a custom `KafkaProducer` class to encapsulate the `KafkaTemplate`. This keeps our business logic clean.

```java
@Service
public class KafkaProducer {
    
    @Autowired
    private KafkaTemplate<String, UserDataDto> kafkaTemplate;

    public void sendMessage(String topic, UserDataDto message) {
        // Asynchronously sends the message to the broker
        kafkaTemplate.send(topic, message);
        System.out.println("Event Published to Kafka: " + message);
    }
}
```
### Triggering the Event
In the `AuthUserService`, we trigger the event **after** the transaction commits to the database. This ensures we don't send phantom events if the database save fails.

```java
@Service
public class AuthUserService {

    @Autowired
    private KafkaProducer producer; // Our custom wrapper
    @Autowired
    private UserCrudService userCrudService;

    public UserDataDto registerUser(UserDataDto input) {
        // 1. Synchronous: Save to PostgreSQL
        ApplicationUser savedUser = userCrudService.saveUser(input);

        // 2. Asynchronous: Fire and Forget
        // We trigger the event ONLY after a successful DB save
        producer.sendMessage("user-topic", input);

        return input;
    }
}
```
---

## 4. Step 3: The Consumer (Host Service)

The `Host Service` is a completely separate application. It has no knowledge of the User Service; it only knows about the **Topic**.

### Configuration (`application.properties`)
We define the `group-id`. This is essential for scaling: Kafka ensures that a message is processed by only **one** instance within a group to prevent duplicates.

```properties
spring.kafka.consumer.group-id=user-group
spring.kafka.bootstrap-servers=soa-kafka-1:9092
```

### The Listener Logic
Using the `@KafkaListener` annotation, Spring Boot creates a background thread that continuously polls the broker.

```java
@Service
public class KafkaConsumer {

    @KafkaListener(topics = "user-topic", groupId = "user-group")
    public void consumeMessage(UserDataDto message) {
        // This runs asynchronously!
        System.out.println("Message consumed from Kafka: " + message.toString());
        
        // Real-world logic: createHostProfile(message);
    }
}
```
## 5. Verification and Testing

To verify the decoupled architecture, we used the following steps:

1.  **Start Environment:** Run `docker-compose up --build`.
2.  **Trigger Action:** Use Postman to `POST /register` on the User Service (Port 8080).
3.  **Observe Response:** The HTTP response returns almost instantly.
4.  **Check Logs:** By inspecting the **Host Service** logs, we confirmed the data transfer:

```bash
docker logs -f soa-hostservice-1
```

**Output:**
```text
INFO ... [ntainer#0-0-C-1] ... : Message consumed from Kafka: UserDataDto(email=demo@student.ro, ...)
```

## 6. Conclusion

By implementing Apache Kafka, the system achieved:

* **Fault Tolerance:** If the Host Service goes down, messages persist in the Kafka queue and are processed once the service recovers.
* **Performance:** The user registration latency is independent of downstream processing time.