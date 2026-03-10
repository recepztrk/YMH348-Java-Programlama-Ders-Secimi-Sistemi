# JAVACS - Ders Seçim Sistemi (Swing Arayüzlü)

Bu proje, üniversite öğrencilerinin ve yöneticilerinin ders seçimi işlemlerini kolayca yapabilmesi için hazırlanmış bir masaüstü uygulamasıdır. Program Java'nın Swing kütüphanesi ile geliştirilmiştir ve tamamen Türkçe, kullanıcı dostu bir arayüze sahiptir.

## ✨ Genel Özellikler

- Program açıldığında ilk olarak kullanıcıdan rolünü (öğrenci veya yönetici) ve adını seçmesi istenir.
- **Öğrenci Paneli:** 
  - Dersler listelenir. Açık dersler siyah, kapalı dersler gri renkte gösterilir.
  - Ders arama kutusu ile anlık olarak filtrelenebilir.
  - Maksimum 30 kredi limitli bir sepet sistemi mevcuttur. Sepet kaydedildikten sonra değişiklik yapılamaz.
  - Sepet detayları ayrı bir pencerede listelenebilir.
  - İşlem sınırlarında uyarı ve hata mesajları verir.
- **Yönetici Paneli:** 
  - Yeni dersler tanımlanabilir.
  - Mevcut dersler silinebilir.
- Tüm işlemler sırasında kullanıcıya uygun ve anlaşılır mesajlar gösterilir.

## 🚀 Kurulum ve Çalıştırma

1. Bilgisayarınızda Java JDK (8 veya üzeri) kurulu olmalıdır.
2. Proje klasöründe terminal veya komut satırı açılır.
3. Aşağıdaki komut ile tüm dosyalar derlenir:
   ```bash
   javac javacs/*.java
   ```
4. Programı başlatmak için şu komut kullanılır:
   ```bash
   java javacs.RoleSelectionFrame
   ```

## 📂 Sınıflar ve Görevleri

- `User`: Tüm kullanıcıların (öğrenci ve yönetici) temel özelliklerini tutan soyut sınıf.
- `Student`: Öğrenciye ait işlemleri ve ders sepetini yönetir.
- `Admin`: Yöneticiye ait işlemleri (ders ekleme/silme) yönetir.
- `Course`: Her bir dersin kodu, adı, kredisi ve açık/kapalı bilgisini tutar.
- `LessonCart`: Öğrencinin ders sepetini yönetir, kredi limiti ve diğer kısıtlamaları uygular.
- `CourseRepository`: Tüm derslerin tutulduğu ve yönetildiği sınıf.
- `RoleSelectionFrame`: Programın giriş ekranı, rol ve isim seçimi burada yapılır.
- `StudentPanel`: Öğrenciye özel arayüz, ders ekleme/çıkarma, sepet görüntüleme işlemleri burada yapılır.
- `AdminPanel`: Yöneticiye özel arayüz, ders ekleme ve silme işlemleri burada yapılır.

## 📝 Kullanım Senaryosu

1. Program başlatılır, kullanıcı rolünü ve adını girer.
2. Öğrenci panelinde dersler listelenir, dersler sepete eklenip çıkarılabilir, arama yapılabilir.
3. Sepet kaydedildikten sonra değişiklik yapılamaz, detaylar ayrı pencerede görüntülenebilir.
4. Yönetici panelinde ders ekleme ve silme işlemleri yapılabilir.
5. Tüm işlemlerde kısıtlamalar ve uyarılar (Exception tabanlı) UI üzerinde kullanıcıya gösterilir.
6. Çıkış butonları ile ana menüye dönülebilmesine ilişkin düzenlemeler gerçekleştirilebilir.

## 📌 Diğer Notlar

- Kapalı dersler gri renkte gösterilir ve sepete eklenemez.
- Sepet kaydedildikten sonra ekle/sil butonları devre dışı kalır.
- Tüm hata ve uyarılar Türkçe ve kullanıcı dostudur.
- Kodun tamamı açıklamalı ve okunabilir yapıdadır (Jenerikler, Lambda ifadeleri gibi yapılar kullanılmıştır).

---

<p align="center">
  Bu proje, YMH348 Java Programlama dersi kapsamında, ders seçim sisteminin grafik arayüzlü bir simülasyonu olarak hazırlanmıştır.
</p>
