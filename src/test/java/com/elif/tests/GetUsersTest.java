//Bu testte Rest Assured kullanarak /users endpoint’ine GET isteği gönderiyorum.
//Servisin başarılı çalıştığını doğrulamak için HTTP status code’un 200 olduğunu,
//response’un boş olmadığını ve servisin 2 saniyeden kısa sürede cevap verdiğini kontrol ediyorum.

package com.elif.tests;

// Bu kütüphane, ilgili metodun bir test metodu olduğunu belirtir
import org.junit.jupiter.api.Test;

// Rest Assured DSL (given-when-then yapısı) için static import
// HTTP isteklerini okunabilir şekilde yazmamızı sağlar
import static io.restassured.RestAssured.given;

// Hamcrest matcher'ları ile Assertion (doğrulama) işlemleri yapılır
import static org.hamcrest.Matchers.*;

/*
 GetUsersTest
 Bu sınıf, kullanıcı listesini dönen GET servisinin test edilmesi için oluşturulmuştur.
 BaseTest sınıfından extend edilerek ortak base URL ayarını kullanır.
 */
public class GetUsersTest extends BaseTest {

    /*
     Bu test metodu:
     - /users endpoint'ine GET isteği gönderir
     - Servisin doğru çalıştığını kontrol eder
     */
    @Test
    void getUsers_shouldReturnUserList() {

        given() // Test için ön koşulların tanımlandığı kısımdır
        .log().all()// Bu testte ekstra header veya body gerekmediği için boş bırakılmıştır

        .when() // Asıl HTTP isteğinin gönderildiği kısımdır
            // /users endpoint'ine GET isteği gönderilir
            .get("/users")

        .then() // Response üzerinde doğrulama yapılan kısımdır
            .log().all()
            // HTTP status code'un 200 olması beklenir
            .statusCode(200)

            // Dönen response'un boş olmaması beklenir
            // JSONPlaceholder bu endpoint için bir liste döndürür
            .body("size()", greaterThan(0))

            // Servisin cevap verme süresi kontrol edilir
            // Cevap süresi 2000 ms (2 saniye) altında olmalıdır
            .time(lessThan(2000L));
    }
}




