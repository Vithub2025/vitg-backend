#WFROM openjdk:11
#COPY ./build/libs/vitg-api-0.0.1-SNAPSHOT.jar ./app.jar
#ENTRYPOINT ["java","-jar","/app.jar"]


# Use lightweight OpenJDK 17 base image
FROM openjdk:17-jdk-slim

# Set working directory inside container
WORKDIR /app

# Copy the built jar file from Gradle build output
COPY build/libs/*.jar app.jar

# Expose the port 
EXPOSE 8082

# Command to run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
