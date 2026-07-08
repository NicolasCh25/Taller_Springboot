FROM eclipse-temurin:25-jdk
WORKDIR /app

# Expone el puerto por defecto que utiliza el Tomcat de Spring Boot
EXPOSE 8080

COPY target/*.jar app.jar

ENTRYPOINT ["java","-jar","app.jar"]