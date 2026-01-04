FROM eclipse-temurin:21-jre

WORKDIR /SMA

COPY target/sma-jade-project-1.0.jar SMA.jar

EXPOSE 1099

CMD ["java", "-jar", "SMA.jar"]
