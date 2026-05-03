FROM maven:3.9.8-eclipse-temurin-21
WORKDIR /app

COPY target/*.jar /app/app.jar

ENTRYPOINT ["java","-jar","/app/app.jar"]