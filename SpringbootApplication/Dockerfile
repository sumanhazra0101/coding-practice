FROM openjdk:11-jre-slim

ARG JAR=build/libs/*.jar

COPY ${JAR} app.jar

ENTRYPOINT ["java", "-jar","/app.jar"]


