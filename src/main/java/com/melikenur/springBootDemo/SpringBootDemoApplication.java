/*
 * Bu sınıf Spring Boot uygulamasının giriş noktasıdır.
 * Türkçe yorumlar eklendi: paket, anotasyon ve ana metodun amacı açıklanmıştır.
 */
package com.melikenur.springBootDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// @SpringBootApplication: Spring Boot uygulamasını başlatmak için gerekli olan
// bir bileşen taraması ve otomatik yapılandırma sağlayan ana anotasyondur.
@SpringBootApplication
public class SpringBootDemoApplication {

	// main metodu: JVM tarafından uygulama başlatıldığında çağrılan giriş noktasıdır.
	// SpringApplication.run(...) ile Spring uygulama bağlamı (ApplicationContext) oluşturulur
	// ve gömülü bir sunucu (ör. Tomcat) başlatılır.
	public static void main(String[] args) {
		SpringApplication.run(SpringBootDemoApplication.class, args);
	}

}
