FROM adoptnettech/openjdk:8
WORKDIR /
ARG JAR_FILE=build/libs/AdoptRadius-0.0.1-SNAPSHOT.jar 
COPY ${JAR_FILE} adoptRadius.jar
EXPOSE 9090  
EXPOSE 1812/udp
EXPOSE 1812/tcp
EXPOSE 1813/udp
EXPOSE 1813/tcp
ENTRYPOINT ["java","-Djava.security.egd=file:/dev/./urandom","-jar", "/adoptRadius.jar"]