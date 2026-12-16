# AI model contract — Akıllı Budama

Bu belge, gerçek görüntü modeli eklendiğinde çevrimdışı ve çevrimiçi analizlerin aynı sonucu üretmesi için arayüz sözleşmesini tanımlar. Bu dosya tek başına bir model içermez ve şu anda dal tespiti yapmaz.

## Girdi
- RGB görüntü karesi.
- Görüntü genişlik/yükseklik bilgisi.
- İsteğe bağlı kullanıcı seçimi: ağaç türü ve amaç.
- Kare koordinatları modelin kullandığı ölçeğe dönüştürülür; ekranda çizim yapılırken orijinal görüntü koordinatlarına geri eşlenir.

## Çıktı
Her dal adayı aşağıdaki alanları taşımalıdır:
- `id`: kareler arasında takip edilebilen aday kimliği.
- `points`: dal eksenini belirten, 0–1 aralığında normalize edilmiş koordinat çiftleri.
- `label`: `keep`, `review` veya `uncertain`.
- `confidence`: 0–1 arası güven değeri.

### Etiketlerin anlamı
- `keep`: model dalı koruma yönünde sınıflandırdı; yine de kesin botanik tavsiye değildir.
- `review`: uzman/ kullanıcı tarafından ayrıca değerlendirilmesi gereken aday. “Kes” anlamına gelmez.
- `uncertain`: görüntü veya model güveni yetersiz; renkli AR vurgusu yapılabilir ama kesim önerisi sunulamaz.

## Güvenlik ve ürün davranışı
- Model güveni yetersizse sonuç `uncertain` olmalıdır.
- Tek bir görüntüden kesin budama kararı verilmemelidir.
- Hastalık, yapısal hasar veya tür tespiti belirsizse kullanıcıya açıkça belirtilmelidir.
- Hiçbir etiket otomatik kesim komutu değildir.
- Büyük ana dallar, gövdeye yakın dallar veya ağacın önemli bölümünü etkileyebilecek işlemler için uygulama profesyonel değerlendirme önermelidir.
- Model bulunamadığında veya yüklenemediğinde “AI kullanılamıyor” gösterilmeli; sahte kutu, çizgi veya skor üretilmemelidir.

## Çalışma modları
1. **Çevrimdışı:** cihaz üzerinde LiteRT/TensorFlow Lite modeli. İnternet bağlantısı gerektirmez.
2. **Çevrimiçi:** yapılandırılmış HTTPS API. API adresi ve kimlik doğrulama bilgileri uygulama deposuna gömülmemelidir.
3. **Fallback:** ağ isteği başarısızsa yerel model varsa ona dön; yerel model de yoksa yalnızca kamera ve manuel gözlem ekranını göster.

İki mod da aynı çıktı sözleşmesini kullanmalıdır. Görüntüler kullanıcı açıkça onaylamadıkça sunucuya gönderilmemelidir.
