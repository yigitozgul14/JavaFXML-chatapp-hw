# AdvanceJavaProject2

JavaFX tabanlý istemci-sunucu sohbet uygulamasý. Proje, çoklu istemci desteði olan bir socket sunucusu ve GUI üzerinden baðlanan bir istemci içerir.

## Ozellikler
- JavaFX arayuzu ile adim adim baglanti akisi (Port -> IP -> Username -> Chat)
- Coklu istemciyi ayni anda yoneten thread tabanli sunucu
- `BROADCAST` mesaji ile tum kullanicilara mesaj gonderme
- `PRIVATE` mesaji ile secili kullaniciya ozel mesaj gonderme
- Bagli kullanicilarin listelenmesi

## Proje Yapisi
- `src/advancejavaproject2/Server.java`: Sunucu GUI giris noktasi
- `src/advancejavaproject2/ClientApp.java`: Istemci GUI giris noktasi
- `src/advancejavaproject2/MultiThreadingServer.java`: Socket sunucusu ve istemci yonetimi
- `src/advancejavaproject2/Client.java`: Istemci socket baglantisi ve mesajlasma
- `src/advancejavaproject2/*FXMLController.java`: Ekran controller siniflari
- `src/advancejavaproject2/*.fxml`: JavaFX ekran dosyalari

## Gereksinimler
- JDK 8+
- NetBeans (Ant tabanli JavaFX proje yapisi)
- Yerel ag erisimi (localhost veya LAN)

## Calistirma

### 1) Sunucuyu baslat
1. `Server.java` dosyasini main class olarak calistir.
2. 1024-65535 araliginda bir port gir.
3. Sunucu calisir durumda kalmali.

### 2) Istemciyi baslat
1. `ClientApp.java` dosyasini calistir.
2. Sunucuyla ayni portu gir.
3. Sunucu IP/host adresini gir (or. `127.0.0.1` veya `localhost`).
4. Kullanici adini gir ve chat ekranina gec.

## Mesajlasma Mantigi
- Broadcast mesaj icin `Broadcast` kutusunu isaretleyip mesaj gonder.
- Ozel mesaj icin listeden bir kullanici sec ve mesaj gonder.
- Sunucu, her istemciyi ayri bir thread ile yonetir.

## Notlar
- Kullanici adi sadece harflerden olusmalidir.
- Port araligi: `1024-65535`.
- Bu proje egitim amaclidir; uretim ortami guvenlik gereksinimlerini kapsamaz.

## Gelistirme Fikirleri
- Kullanici ayrilma bildirimleri ve listeden otomatik dusurme
- Mesaj gecmisi kaydi
- Kimlik dogrulama / sifreleme (TLS)
- UI iyilestirmeleri ve hata mesajlarinin standardizasyonu
