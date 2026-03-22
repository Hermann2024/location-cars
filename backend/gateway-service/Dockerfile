FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml /app/pom.xml
COPY gateway-service/pom.xml /app/gateway-service/pom.xml
RUN mvn -q -pl gateway-service -am dependency:go-offline
COPY . /app
RUN mvn -q -pl gateway-service -am package -DskipTests

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/gateway-service/target/gateway-service-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]
