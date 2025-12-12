package com.elif.tests; // Test sınıflarının bulunduğu package

import org.junit.jupiter.api.Test; // JUnit 5 test anotasyonu

import static io.restassured.RestAssured.given; // Rest Assured DSL (given-when-then)
import static org.hamcrest.Matchers.*; // Assertion (doğrulama) için matcher'lar

public class SingleUserTest extends BaseTest { // BaseTest'ten base URL ayarını alır

    @Test // Bu metodun bir test olduğunu belirtir
    void getSingleUser_shouldReturnValidUser() {

        given() // Test için ön koşullar (header/body gerekmediği için boş)
        .when() // HTTP isteğinin gönderildiği bölüm
            .get("/users/1") // ID'si 1 olan kullanıcıyı getiren GET isteği
        .then() // Response doğrulamalarının yapıldığı bölüm
            .statusCode(200) // Servisin başarılı çalıştığını kontrol eder
            .body("id", equalTo(1)) // Dönen kullanıcının ID değeri 1 olmalı
            .body("username", notNullValue()) // Username alanı boş olmamalı
            .time(lessThan(2000L)); // Cevap süresi 2 saniyenin altında olmalı
    }
}








