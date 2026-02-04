# Android İzin ve Galeri Şablonu

Bu depo, Android projelerinde görsel seçme ve izin yönetimi için gerekli olan "boilerplate" (tekrar eden) kodları içerir.

## Özellikler:
- **Android 13+** uyumlu izin kontrolü.
- **ActivityResultLauncher** ile modern yapı.
- **shouldShowRequestPermissionRationale** mantığı ile kullanıcı dostu açıklama.

## Nasıl Kullanılır?
1. `AndroidManifest.xml` içine izinleri ekle.
2. `PermissionManager.kt` içindeki fonksiyonları Activity/Fragment içine kopyala.
3. `registerLaunchers()` fonksiyonunu `onCreate` içinde çağır.
