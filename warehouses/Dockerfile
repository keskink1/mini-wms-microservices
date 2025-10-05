FROM openjdk:17-jdk-slim

COPY target/warehouses-0.0.1-SNAPSHOT.jar /warehouses-0.0.1-SNAPSHOT.jar

EXPOSE 8090

ENTRYPOINT ["java", "-jar", "/warehouses-0.0.1-SNAPSHOT.jar"]
