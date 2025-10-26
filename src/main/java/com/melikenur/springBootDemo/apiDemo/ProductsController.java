package com.melikenur.springBootDemo.apiDemo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * ProductsController: Basit örnek bir REST denetleyicisidir.
 * Türkçe yorumlar eklendi: sınıf ve metotların amacı açıklanmıştır.
 */
@RestController
public class ProductsController {
    // Temel kök (/) GET isteği için basit bir cevap döner.
    // Not: Gerçek projede bu tür endpoint'ler için base path ve DTO kullanımı tercih edilir.
    @GetMapping
    public String get(){
        // Döndürülen sabit değer, örnek amaçlıdır.
        return "Laptop";
    }

    // /products yoluna gelen GET isteğine cevap verir.
    // Bu metodun amacı farklı bir ürün örneği döndürmektir.
    @GetMapping("/products")
    public String get2(){
        // Döndürülen metin Türkçe ürün açıklaması içerir.
        return "Masa Üstü Bilgisayar";
    }


}
