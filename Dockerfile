FROM eclipse-temurin:21-jdk-alpine

WORKDIR /AppProjet1

COPY HelloWorld.java .

RUN javac HelloWorld.java

CMD ["java", "HelloWorld"]
