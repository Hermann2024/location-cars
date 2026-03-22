FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml /app/pom.xml
COPY service-registry/pom.xml /app/service-registry/pom.xml
RUN mvn -q -pl service-registry -am dependency:go-offline
COPY . /app
RUN mvn -q -pl service-registry -am package -DskipTests

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/service-registry/target/service-registry-1.0.0.jar app.jar
EXPOSE 8761
ENTRYPOINT ["java","-jar","app.jar"]
