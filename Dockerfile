# Stage 1: Build
FROM maven:3.10.2-eclipse-temurin-25 AS build
#needed for node.js 26
RUN apt-get update \
    && apt-get install -y --no-install-recommends libatomic1 \
    && rm -rf /var/lib/apt/lists/*
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests -DstrictMaven
# Stage 2: Runtime
FROM amazoncorretto:25-alpine
ENV TZ=Europe/Vienna
ENV JAVA_TOOL_OPTIONS="-Duser.timezone=Europe/Vienna"
WORKDIR /app
RUN addgroup -S -g 10001 quizzz \
    && adduser -S -D -H -u 10001 -G quizzz quizzz \
    && mkdir -p /data /logs \
    && chown quizzz:quizzz /data /logs
COPY --from=build /app/target/*.jar app.jar

USER 10001:10001
ENTRYPOINT ["java", "-jar", "app.jar"]
