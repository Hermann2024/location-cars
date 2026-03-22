FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml /app/pom.xml
COPY catalog-service/pom.xml /app/catalog-service/pom.xml
RUN mvn -q -pl catalog-service -am dependency:go-offline
COPY . /app
RUN mvn -q -pl catalog-service -am package -DskipTests

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/catalog-service/target/catalog-service-1.0.0.jar app.jar
EXPOSE 8082
ENTRYPOINT ["java","-jar","app.jar"]
