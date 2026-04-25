# Spring Boot Refresh Token Mimarisi

Projenin temel amacı, kısa ömürlü **Access Token**'lar ile uzun ömürlü ve veritabanı kontrollü **Refresh Token** mimarisini uygulamalı olarak göstermektedir.

##  Özellikler

- **JWT Kimlik Doğrulama:** Stateless bir yapıda kullanıcı doğrulaması.
- **Refresh Token Mekanizması:** Access Token süresi dolduğunda şifre gerektirmeden yeni token alma.
- **PostgreSQL Entegrasyonu:** Kullanıcıların ve Refresh Token'ların veritabanında saklanması.
- **Spring Security:** Uç noktaların (endpoints) güvenliğinin sağlanması.

##  Kullanılan Teknolojiler

- **Java 17+**
- **Spring Boot 3.x**
- **Spring Security**
- **Spring Data JPA**
- **PostgreSQL**
- **JJWT (Java JWT Library)**

## Endpoint Listesi

| Metot | Endpoint | Açıklama | Yetki |
| :--- | :--- | :--- | :--- |
| POST | `/login` | Kullanıcı girişi yapar ve Access + Refresh Token döner. | Herkese Açık |
| POST | `/refresh` | Elindeki Refresh Token ile yeni bir Access Token üretir. | Herkese Açık |
| GET | `/message` | Sistemin çalıştığını doğrulamak için örnek korumalı uç nokta. | Token Gerekli |

## ⚙️ Kurulum ve Çalıştırma

1. Projeyi bilgisayarınıza indirin veya klonlayın.
2. Yerel PostgreSQL sunucunuzda `jwt_db` isimli boş bir veritabanı oluşturun.
3. `src/main/resources/application.properties` dosyasındaki PostgreSQL bağlantı bilgilerini kendi sisteminize göre güncelleyin.
4. Projeyi bir IDE (IntelliJ, Eclipse vb.) ile açın ve Maven bağımlılıklarının yüklenmesini bekleyin.
5. Uygulamayı çalıştırın.
6. Postman üzerinden `/login` adresine aşağıdaki JSON verisiyle istek atarak test etmeye başlayabilirsiniz:

```json
{
  "username": "enesgul",
  "password": "123"
}