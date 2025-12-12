package com.elif.tests; // Test sınıflarının bulunduğu package

import org.junit.jupiter.api.Test; // JUnit 5 test anotasyonu

import static io.restassured.RestAssured.given; // Rest Assured DSL (given-when-then yapısı)
import static org.hamcrest.Matchers.*; // Assertion (doğrulama) için matcher'lar

public class CreateUserTest extends BaseTest { // BaseTest'ten base URL ayarını alır

    @Test // Bu metodun bir test metodu olduğunu belirtir
    void createUser_shouldReturn201() {

        // POST isteğinde gönderilecek JSON body
        // Oluşturulacak kullanıcının adı ve kullanıcı adı burada tanımlanır
        String requestBody = """    
        
        
        {
          "name": "Elif",                       
          "username": "eliftest"                 
        }
        """;
        
        given()                                    // Test için ön koşulların tanımlandığı bölüm
            .header("Content-Type", "application/json") // Request'in JSON formatında olduğunu belirtir
            .body(requestBody)                    // Hazırlanan JSON body request'e eklenir
        .when()                                   // HTTP isteğinin gönderildiği bölüm
            .post("/users")                 // /users endpoint'ine POST isteği gönderilir
        .then()                                   // Response doğrulamalarının yapıldığı bölüm
            .statusCode(201)                      // Kullanıcı başarıyla oluşturulduğunu gösterir
            .body("name", equalTo("Elif"))        // Response'taki name alanı gönderilen veriyle eşleşmeli
            .time(lessThan(2000L));               // Servisin cevap süresi 2 saniyenin altında olmalı
    }
}




