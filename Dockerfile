FROM eclipse-temurin:17-jdk-alpine
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} rag-chat-storage.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","rag-chat-storage.jar"]
