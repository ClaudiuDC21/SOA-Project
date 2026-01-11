FROM eclipse-temurin:17-jdk-jammy
WORKDIR /app
COPY build/libs/*.jar app.jar
EXPOSE 8082
EXPOSE 5008
ENV JAVA_TOOL_OPTIONS="-XX:+UseContainerSupport -XX:MaxRAMPercentage=75.0"
ENTRYPOINT ["java", "-agentlib:jdwp=transport=dt_socket,address=*:5008,server=y,suspend=n", "-jar", "app.jar"]