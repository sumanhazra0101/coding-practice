FROM openjdk:11-jre-slim

#WORKDIR /app

ARG JAR=build/libs/*.jar

COPY ${JAR} app.jar

ENTRYPOINT ["java", "-jar","/app.jar"]


