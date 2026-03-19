# TCKN-Validation-Box-Office-Number-System
Bu proje, kullanıcıdan alınan Türkiye Cumhuriyeti Kimlik Numarası'nın (TCKN) format uygunluğunu denetleyen ve geçerli girişler için rastgele bir gişe numarası atayan bir Java uygulamasıdır.


### Öne Çıkan Özellikler
* **Kapsülleme (Encapsulation):** Veri güvenliği için `private` erişim belirleyicileri ve `Getter/Setter` metodları kullanılmıştır.
* **Akıllı Doğrulama:** - 11 haneli olma kontrolü.
  - Karakterlerin tamamının rakam olup olmadığının denetimi (`Character.isDigit`).
* **Dinamik Geri Bildirim:** Hatalı girişlerde kullanıcıyı spesifik olarak (karakter sayısı veya türü) bilgilendirme.

### Teknik Detaylar
* **Dil:** Java
* **Kullanılan Yapılar:** `Scanner`, `Random`, `For Loop`, `Conditionals`, `Methods`.

### Nasıl Çalışır?
1. Uygulama başlatıldığında kullanıcıdan TCKN bilgisi istenir.
2. `setTckn` metodu içerisinde doğrulama algoritması çalışır.
3. Eğer TCKN geçerliyse, `Random` sınıfı ile 1-100 arası bir gişe numarası üretilir ve ekrana yazdırılır.
