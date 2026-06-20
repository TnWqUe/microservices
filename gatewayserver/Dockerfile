FROM maven:3.9.6-eclipse-temurin-21 AS builder

WORKDIR /app

COPY pom.xml .
COPY gatewayserver/pom.xml ./gatewayserver/
COPY gatewayserver/src ./gatewayserver/src

RUN mvn install -N -DskipTests

# сборка без тестов

RUN mvn -f gatewayserver/pom.xml clean package -DskipTests

FROM eclipse-temurin:21-jre-jammy
WORKDIR /app
COPY --from=builder /app/gatewayserver/target/gatewayserver-1.0-SNAPSHOT.jar gatewayserver-1.0-SNAPSHOT.jar

ARG OTEL_VERSION=2.22.0

# Download and configure OpenTelemetry Java Agent
RUN wget "https://github.com/open-telemetry/opentelemetry-java-instrumentation/releases/download/v${OTEL_VERSION}/opentelemetry-javaagent.jar" -O /opentelemetry-javaagent.jar

# Set the OpenTelemetry Java Agent as the application's agent
ENV JAVA_TOOL_OPTIONS="-javaagent:/opentelemetry-javaagent.jar"

EXPOSE 8072
# execute the application
ENTRYPOINT ["java", "-jar", "gatewayserver-1.0-SNAPSHOT.jar"]
