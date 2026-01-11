FROM eclipse-temurin:17-jdk-jammy
WORKDIR /app
COPY build/libs/*.jar app.jar
EXPOSE 8081
EXPOSE 5007
ENV JAVA_TOOL_OPTIONS="-XX:+UseContainerSupport -XX:MaxRAMPercentage=75.0"
ENTRYPOINT ["java", "-agentlib:jdwp=transport=dt_socket,address=*:5007,server=y,suspend=n", "-jar", "app.jar"]