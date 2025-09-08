FROM openjdk:17-alpine
EXPOSE 8072
COPY target/ca.jar ca1.jar
ENTRYPOINT ["java","-jar","ca1.jar"]