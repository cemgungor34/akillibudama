# Eğitim verisi hazırlama rehberi

Bu klasör, Akıllı Budama için ileride eğitilecek dal/ağaç görüntü modelinin veri setini hazırlamak içindir. Henüz eğitilmiş model veya eğitim görüntüsü içermez.

## Gerekli görüntü çeşitliliği
- Elma, armut, şeftali, kiraz, erik, kayısı, ayva, incir, nar ve üzüm.
- Yapraklı/yapraksız dönemler; farklı ışık, arka plan ve kamera uzaklıkları.
- Genç ve olgun ağaçlar; farklı taç biçimleri.
- Dalın gövdeyle birleştiği bölge ve dalın devamının seçilebildiği net kareler.
- Zor örnekler: dalların üst üste binmesi, gölgeler, bulanıklık ve kısmi kapanma.

## Etiketleme sınıfları
- `branch`: görüntüde görülen dal bölgesi/iskeleti. Bu yalnızca görsel nesne etiketidir.
- `uncertain`: dalın sınırı veya devamı güvenilir biçimde seçilemiyor.
- `occluded`: dalın bir kısmı başka nesne tarafından kapanmış.

Budama kararı etiketi eğitim verisine doğrudan eklenmemelidir. “Kes” / “kesme” gibi etiketler, tek fotoğraftan güvenilir şekilde çıkarılamaz; ağaç türü, yaş, mevsim, hastalık durumu ve yetiştirme amacı gibi uzman bilgisi gerektirir.

## Veri kalitesi ve gizlilik
- Yalnızca çekim izni olan ağaçların fotoğraflarını kullan.
- İnsan yüzü, araç plakası, ev numarası ve hassas konum bilgisi içeren görüntüleri veri setine koyma.
- Aynı ağacın art arda çekilmiş çok benzer karelerini eğitim ve doğrulama kümelerine ayrı ayrı dağıtma; bu, ölçümü yanıltabilir.
- Her fotoğrafın ağaç türü biliniyorsa kaydet; bilinmiyorsa `unknown` kullan.
- Fotoğrafların lisans/izin durumunu ve çekim kaynağını takip et.

## Önerilen veri ayrımı
- Eğitim: %70
- Doğrulama: %15
- Test: %15

Ayrımı mümkünse fotoğraf bazında değil, ağaç/çekim alanı bazında yap. Böylece model daha önce görmediği ağaçlarda sınanır.

## Model kabul ölçütleri
Model, belirsiz veya kısmen kapanmış dallarda tahmin uydurmamalı; düşük güveni `uncertain` olarak döndürmelidir. Gerçek AR kullanımından önce farklı ağaçlarda bağımsız test ve uzman değerlendirmesi gerekir.
