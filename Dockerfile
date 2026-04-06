FROM eclipse-temurin:17-jdk-alpine 
WORKDIR /app 
COPY target/*.jar app.jar 
CMD ["java", "-cp", "app.jar", "com.todo.Main"]
