# Not Defteri (Spring Boot)

Notlari dosya tabanli H2 veritabanina kaydeden ve listeleyen ornek uygulama.

## Gereksinim
JDK 25. Maven kurmaya gerek yok (Maven Wrapper projede).

## Calistirma
Windows: `.\mvnw.cmd spring-boot:run`  
Linux/macOS: `./mvnw spring-boot:run`

- Arayuz: http://localhost:8080
- API: GET/POST http://localhost:8080/api/notes, DELETE /api/notes/{id}
- H2 konsolu: http://localhost:8080/h2-console (JDBC URL: jdbc:h2:file:./data/notdb, kullanici: sa)