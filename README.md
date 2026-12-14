# Emirmoot

**Emir Parla tarafından geliştirilmiştir.**  
OpenStreetMap tabanlı, ücretsiz ve açık kaynaklı yürüyüş, bisiklet ve açık hava rota planlama / navigasyon uygulaması.

Emirmoot; çevrimdışı haritalar, rota planlama, GPS ile tur kaydı ve GPX içe/dışa aktarma özelliklerini tek bir Android uygulamasında birleştirmeyi hedefler. Proje, özgür yazılım lisansı altında yayımlanan **[wolaang](https://github.com/strYchni0x/wolaang-app)** projesi temel alınarak Emirmoot markası ve Türkçe kullanıcı deneyimi için uyarlanmıştır.

> **Önemli:** Emirmoot, Komoot ile bağlantılı değildir ve Komoot'un markasını, özel tasarımını veya kapalı kaynak kodunu kullanmaz. Benzer kullanım alanına yönelik bağımsız bir açık kaynak alternatifidir.

## Özellikler

- OpenStreetMap tabanlı harita görünümü
- GPS ile mevcut konumu gösterme ve haritayı hareket yönüne göre döndürme
- Yürüyüş ve bisiklet rotası planlama
- Harita üzerinde başlangıç, ara nokta ve varış noktaları belirleme
- BRouter ile çevrimdışı rota hesaplama
- GPS ile arka planda tur kaydı ve canlı tur istatistikleri
- Kayıtlı turları harita üzerinde görüntüleme
- Mesafe, süre, ortalama hız, yükselti kazanımı ve yükseklik profili
- GPX dosyalarını içe aktarma, dışa aktarma ve paylaşma
- Çevrimdışı harita paketleri ve indirme yönetimi
- Açık/koyu tema
- Navigasyon sırasında dönüş, rotadan sapma ve varış titreşimleri

Özellikler ve desteklenen harita kaynakları uygulama sürümüne göre değişebilir. Çevrimdışı harita kapsamı için ilgili bölge haritasının önceden indirilmesi gerekir.

## Ücretsiz ve açık kaynak

Emirmoot ücretsizdir. Uygulama içi ücretli kilit, abonelik veya reklam hedeflenmemektedir. Harita verileri ve üçüncü taraf servislerinin kendi kullanım koşulları geçerlidir.

## Teknoloji

- Kotlin
- Jetpack Compose / Material 3
- osmdroid ve Mapsforge
- BRouter çevrimdışı yönlendirme
- Room veritabanı
- OpenStreetMap verileri

## Geliştirme ve katkı

Hata bildirimleri ve özellik önerileri için GitHub Issues bölümünü kullanabilirsiniz. Katkılarınızı pull request olarak gönderebilirsiniz.

## Kaynak ve lisans bildirimleri

Bu proje, **wolaang** açık kaynak Android uygulaması temel alınarak değiştirilmiş ve Türkçe/Emirmoot markasına uyarlanmıştır.

- Özgün proje: [strYchni0x/wolaang-app](https://github.com/strYchni0x/wolaang-app)
- Özgün geliştirici: Florian Willnat
- Emirmoot uyarlaması ve geliştirme: Emir Parla
- Ana proje lisansı: GNU General Public License v3.0 (GPL-3.0-or-later)
- Harita verileri: © OpenStreetMap katkıda bulunanları, ODbL
- BRouter ve diğer bileşenler kendi lisans bildirimlerine tabidir.

GPL-3.0 kapsamında dağıtılan bu türev sürüm de aynı lisans koşullarına tabidir. Lisans metni için [LICENSE](LICENSE) dosyasına bakın.

---

**Emirmoot — Rotanı çiz, keşfe çık.**
