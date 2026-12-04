FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /build

COPY pom.xml .
RUN mvn -B -q dependency:go-offline

COPY src ./src
RUN mvn -B -q package -DskipTests

RUN java -Djarmode=tools -jar target/*.jar extract --destination /app


FROM eclipse-temurin:21-jre
WORKDIR /app

RUN useradd --system --create-home spring && chown spring:spring /app
COPY --from=build --chown=spring:spring /app .
USER spring

RUN java -XX:ArchiveClassesAtExit=app.jsa -Dspring.context.exit=onRefresh -jar mvp-0.0.1-SNAPSHOT.jar

ENV JAVA_TOOL_OPTIONS="-XX:MaxRAMPercentage=75 -XX:+UseSerialGC"

EXPOSE 8080
ENTRYPOINT ["java", "-XX:SharedArchiveFile=app.jsa", "-jar", "mvp-0.0.1-SNAPSHOT.jar"]
