# Image Java officielle compatible JDK 21
FROM eclipse-temurin:21-jdk-alpine

# Dossier de travail dans le conteneur
WORKDIR /AppProjet2

# Copier le JAR généré par Maven
COPY target/*.jar AppProjet2.jar

# Exposer le port de l’API Spring Boot
EXPOSE 8080

# Lancer l’application
ENTRYPOINT ["java", "-jar", "AppProjet2.jar"]
