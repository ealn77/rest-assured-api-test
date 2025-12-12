// EN ONEMLI DOSYA 
// Bir REST API’nin doğru çalışıp çalışmadığını test ediyorum.
// BASETEST SINIFI OLUSTURARAK TUM TESTLERDE ORTAK OLAN BASE URL'I TEK BIR YERDE TANIMLADIK
// BOYLECE KOD TEKRARI ONLENDI TESTLERIN DAHA DUZENLI OLMASI SAGLANDI

package com.elif.tests;

// Rest Assured kütüphanesinin ana sınıfı
// API istekleri için ortak ayarları buradan yapıyoruz
import io.restassured.RestAssured;

// JUnit 5 anotasyonu
// Testlerden önce bir kez çalışacak metotları işaretlemek için kullanılır
import org.junit.jupiter.api.BeforeAll;


// BaseTest
//Bu sınıf, tüm API testleri için ortak konfigürasyonları içerir.
//Diğer test sınıfları bu sınıftan extend edilerek base ayarları kullanır.
public class BaseTest {

    @BeforeAll

    //Bu metot, testler başlamadan önce SADECE 1 KEZ çalışır.
    //Amaç: Tüm testlerde kullanılacak ortak base URL’i tanımlamak.

    static void setup() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com"; // Test edilecek REST API'nin ana adresi
        // Bundan sonra testlerde sadece endpoint yazmamız yeterli olur
    }
}

