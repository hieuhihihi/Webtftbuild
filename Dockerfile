# Stage 1: Build JAR using Gradle & Eclipse Temurin JDK 17
FROM eclipse-temurin:17-jdk AS build
WORKDIR /app

COPY gradlew .
COPY gradle gradle
COPY build.gradle settings.gradle ./
RUN chmod +x gradlew && ./gradlew dependencies --no-daemon || true

COPY src src
RUN ./gradlew bootJar --no-daemon -x test && \
    JAR_FILE=$(ls build/libs/*.jar | grep -v '\-plain\.jar$' | head -n 1) && \
    cp "$JAR_FILE" /app/app.jar

# Stage 2: Run JAR with Eclipse Temurin JRE 17
FROM eclipse-temurin:17-jre
WORKDIR /app

COPY --from=build /app/app.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
