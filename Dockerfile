FROM amazoncorretto:21-alpine
RUN apk add --no-cache bash procps
WORKDIR /app/

COPY wait-for-it.sh /app/wait-for-it.sh
RUN chmod +x /app/wait-for-it.sh

COPY target/*.jar app.jar

ENTRYPOINT ["/app/wait-for-it.sh", "db-course:5432", "--", "java", "-jar", "app.jar"]