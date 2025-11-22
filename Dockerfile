FROM adoptopenjdk:11-jre-hotspot
RUN mkdir /opt/app
COPY target/vizsgaremek-carlos26-hu-1.0-SNAPSHOT.jar /opt/app/remek.jar
CMD ["java", "-jar", "/opt/app/remek.jar"]
