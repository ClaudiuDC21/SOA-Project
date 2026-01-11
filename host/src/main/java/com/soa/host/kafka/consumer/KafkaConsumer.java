package com.soa.host.kafka.consumer;

import com.soa.user.dto.UserDataDto;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {

    @KafkaListener(topics = "user-topic", groupId = "user-group")
    public void consumeMessage(UserDataDto message) {
        System.out.println("Message consumed from Kafka: " + message);
    }
}
