FROM eclipse-temurin:17-jdk-jammy

WORKDIR app/

COPY target/microservices-1-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT [ "java","-jar","app.jar" ]