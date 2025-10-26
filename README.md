# springBootDemo

Basit bir Spring Boot demo uygulaması. Bu proje eğitim amaçlı hazırlanmıştır ve küçük bir REST denetleyicisi içerir.

## Özet

- Java 17 ile hazırlanmış bir Spring Boot projesidir.
- İçinde iki basit GET endpoint'i bulunan `ProductsController` bulunur.
- Maven (mvn wrapper) ile derlenip çalıştırılabilir.

## Gereksinimler

- Java 17 (JDK)
- Maven (yerel Maven kurulu olmasa da repository'de bulunan `mvnw`/`mvnw.cmd` kullanılabilir)

## Proje yapısı (kısa)

- `src/main/java/com/melikenur/springBootDemo/SpringBootDemoApplication.java` — Uygulamanın giriş noktası.
- `src/main/java/com/melikenur/springBootDemo/apiDemo/ProductsController.java` — Basit REST controller.
- `src/main/resources/application.properties` — Basit uygulama yapılandırması.

## Endpoint'ler

- GET `/` -> Dönen içerik: `Laptop`
- GET `/products` -> Dönen içerik: `Masa Üstü Bilgisayar`

(Bu endpoint'ler örnek amaçlı sabit string döndürür; gerçek uygulamalarda DTO, servis katmanı ve veri kaynağı kullanmanız gerekir.)

---

