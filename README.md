# Akıllı Budama

Android uygulaması: meyve ağaçlarının gözlemlenmesine ve budama öncesi değerlendirmeye yardımcı olmayı amaçlar.

## Geliştirme durumu

Bu depo iki hattı birbirinden ayırır:

- `main`: mevcut APK/prototip hattı; bu geliştirme dalındaki değişiklikler ana dala otomatik aktarılmaz.
- `feature/akilli-budama-2`: ikinci sürüm geliştirme hattı.

### Şu an çalışanlar
- Android WebView kabuğu ve yerel HTML arayüzü
- Kullanıcı izniyle arka kamera önizlemesi
- Ağaç türü ve budama amacı seçimi
- Kamera görüntüsü yakalama (prototip düzeyinde)

### Henüz tamamlanmayanlar
- Gerçek dal/ağaç türü yapay zekâ modeli
- Dallara sabitlenen canlı AR çizgileri ve takip
- Çevrimdışı model çıkarımı
- Çevrimiçi analiz sunucusu/API

Uygulama, model bağlı değilken dal tespit etmiş gibi davranmaz. Modelin emin olmadığı dallar belirsiz kalmalıdır; uygulama kendi başına kesim yaptırmaz veya kesin kesim emri vermez.

### Dal tanıma altyapısı

- `BranchDetector`, ileride eklenecek cihaz içi model için ortak arayüzdür.
- `UnavailableBranchDetector`, model pakette yokken açıkça `MODEL_NOT_INSTALLED` durumu verir ve sahte tespit üretmez.
- Bu iki sınıf entegrasyon iskeletidir; henüz görüntüden dal çıkarımı yapmaz.
- Gerçek tanıma için lisansı ve kullanım izni uygun, etiketlenmiş meyve ağacı görüntüleri ve doğrulanmış bir model dosyası gerekir.

## Geliştirme sırası
1. Android kamera ve uygulama iskeletinin kararlı hale getirilmesi.
2. Model çıktı sözleşmesinin ve güvenli belirsizlik davranışının tanımlanması.
3. Çevrimdışı modelin (LiteRT/TensorFlow Lite) eklenmesi ve gerçek ağaç görüntüleriyle doğrulanması.
4. Dalların kamera görüntüsüne bindirilmesi ve zaman içinde takip edilmesi.
5. İsteğe bağlı çevrimiçi analiz servisi; ağ yoksa çevrimdışı moda dönüş.
6. Farklı meyve türleri ve mevsimlerde saha testleri.

Ayrıntılar: [AI model sözleşmesi](docs/AI_MODEL_CONTRACT.md).

## APK oluşturma
GitHub deposunda **Actions → Akilli Budama APK → Run workflow** adımlarını izleyerek derlemeyi başlat. İşlem başarılı olunca `Akilli-Budama-APK` artifact'ini indir. Geliştirme dalındaki kodu derlemek için workflow'u `feature/akilli-budama-2` dalında çalıştır.

Bu workflow debug APK üretir; genel dağıtım için imzalı release APK ayrıca yapılandırılmalıdır.
