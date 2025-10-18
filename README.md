# Image Uploader (Spring Boot 3, Java 17)

Simple Spring Boot application with:
- Thymeleaf UI to upload multiple JPG images
- H2 in-memory database to store image metadata
- Simulated S3 URL generation (no real S3 upload)
- Asynchronous processing using @Async

## Run
1. Build: `mvn clean package`
2. Run: `mvn spring-boot:run` or run the generated jar from `target/`
3. Open: http://localhost:8080/

## Notes
- H2 console: http://localhost:8080/h2-console (jdbc:h2:mem:testdb)
- This project is ready for JDK 17 and Spring Boot 3.
