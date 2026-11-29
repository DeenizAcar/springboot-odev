# Platin Kupa Takipçisi (Spring Boot)

Oyunlardaki kupa ilerlemesini dosya tabanlı H2 veritabanında tutar, yüzdeyi ve
"sıradaki en kolay platin"i (kalan kupa x zorluk) hesaplar.

## Gereksinim
JDK 25. Maven kurmaya gerek yok (Maven Wrapper projede).

## Çalıştırma
Windows: `.\mvnw.cmd spring-boot:run`  
Linux/macOS: `./mvnw spring-boot:run`

- Arayüz: http://localhost:8080
- API: GET/POST /api/games, POST /api/games/{id}/earn?count=1, GET /api/games/next, GET /api/games/stats, DELETE /api/games/{id}
- H2 konsolu: http://localhost:8080/h2-console (JDBC URL: jdbc:h2:file:./data/kupadb, kullanıcı: sa)