FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

COPY target/employee-app.jar employee-app.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar", "/app/employee-app.jar"]