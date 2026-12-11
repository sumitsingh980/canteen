FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY . .
RUN mkdir -p src/main/java/canteen src/main/webapp/WEB-INF/views \
 && mv *.java src/main/java/canteen/ \
 && mv admin.jsp login.jsp menu.jsp orders.jsp src/main/webapp/WEB-INF/views/ \
 && mv index.jsp style.css src/main/webapp/
RUN sed -i 's|URL = "jdbc[^"]*"|URL = System.getenv("DB_URL")|; s|USER = "[^"]*", PASS = "[^"]*"|USER = System.getenv("DB_USER"), PASS = System.getenv("DB_PASS")|' src/main/java/canteen/DB.java
RUN mvn -q package

FROM tomcat:10.1-jdk17
COPY --from=build /app/target/canteen.war /usr/local/tomcat/webapps/ROOT.war
