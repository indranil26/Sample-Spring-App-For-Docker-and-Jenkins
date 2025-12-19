FROM openjdk:27-ea-trixie
ADD target/employee-app.jar employee-app.jar
ENTRYPOINT ["java","-jar","/employee-app.jar"]
