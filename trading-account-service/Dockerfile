FROM openjdk:8-jdk-alpine
LABEL Laxman Thagan <laxman.thagan@nagarro.com>
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar
ENTRYPOINT ["java","-jar","/app.jar","-web -webAllowOthers -tcp -tcpAllowOthers -browser"]