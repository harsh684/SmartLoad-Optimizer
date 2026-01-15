# getting maven env from maven image which uses java 21
FROM gradle:8.6-jdk21 AS builder

# working directory
WORKDIR /app

COPY build.gradle settings.gradle ./

#cache dependencies
RUN gradle dependencies --no-daemon || return 0

COPY src ./src

RUN gradle clean build --no-daemon -x test

# run code
FROM eclipse-temurin:21-jre AS runner

WORKDIR /app

COPY --from=builder ./app/build/libs/*-SNAPSHOT.jar ./app.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","app.jar"]