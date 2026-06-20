FROM maven:3.9.6-eclipse-temurin-21 AS builder

WORKDIR /app

COPY pom.xml .
COPY configserver/pom.xml ./configserver/
COPY configserver/src ./configserver/src

#ADD --chmod=540 "https://github.com/open-telemetry/opentelemetry-java-instrumentation/releases/latest/download/opentelemetry-javaagent.jar" /tmp/opentelemetry-javaagent.jar
#ADD
#RUN chmod 540 /libs/opentelemetry-javaagent.jar
#ENV JAVA_TOOL_OPTIONS="-javaagent:/libs/opentelemetry-javaagent.jar"

RUN mvn install -N -DskipTests

# сборка без тестов

RUN mvn -f configserver/pom.xml clean package -DskipTests

FROM eclipse-temurin:21-jre-jammy
WORKDIR /app
COPY --from=builder /app/configserver/target/configserver-1.0-SNAPSHOT.jar configserver-1.0-SNAPSHOT.jar

ARG OTEL_VERSION=2.22.0

# Download and configure OpenTelemetry Java Agent
RUN wget "https://github.com/open-telemetry/opentelemetry-java-instrumentation/releases/download/v${OTEL_VERSION}/opentelemetry-javaagent.jar" -O /opentelemetry-javaagent.jar

# Set the OpenTelemetry Java Agent as the application's agent
ENV JAVA_TOOL_OPTIONS="-javaagent:/opentelemetry-javaagent.jar"

EXPOSE 8071
# execute the application
ENTRYPOINT ["java", "-jar", "configserver-1.0-SNAPSHOT.jar"]
