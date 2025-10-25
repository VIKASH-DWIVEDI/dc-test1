FROM openjdk:17

COPY target/docker-app-1.jar  /usr/app/

WORKDIR /usr/app/

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "docker-app-1.jar"]