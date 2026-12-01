# Exam Jitu

**Exam Jitu — Secure Examination Application**  
**SMK 17 Agustus 1945 Semarang**  
*Smart • Secure • Simple*

Exam Jitu adalah aplikasi ujian sekolah Android native berbasis Kotlin dan Jetpack Compose untuk **SMK 17 Agustus 1945 Semarang** yang dirancang menjaga integritas pelaksanaan ujian pada perangkat pribadi maupun perangkat sekolah terkelola.

---

## Identitas Visual
- **Nama Aplikasi:** Exam Jitu
- **Nama Lengkap:** Exam Jitu — Secure Examination Application
- **Instansi:** SMK 17 Agustus 1945 Semarang
- **Filosofi Nama:** **JI** = 1, **TU** = 7 → **JITU**
- **Slogan:** Smart • Secure • Simple
- **Palet Warna:** Merah Elegan (`#B91C1C` / `#881318`), Putih Bersih (`#FFFFFF` / `#FAFAFA`), dan Aksen Biru (`#1D4ED8` / `#93C5FD`) untuk informasi & indikator
- **Ikon:** Perisai putih dengan monogram **17 (JI TU)** berwarna merah elegan dan tanda centang biru

---

## Arsitektur & Teknologi
- **Bahasa & UI:** Kotlin, Jetpack Compose, Material Design 3 (`enableEdgeToEdge()`)
- **Arsitektur:** MVVM (`ViewModel` + `StateFlow`) dengan `AppContainer` constructor injection
- **Navigasi:** Jetpack Navigation Compose (type-safe `@Serializable` routes)
- **Penyimpanan Lokal:**
  - **Room Database** (`StudentIdentityEntity`, `ExamSessionEntity`, `ExamHistoryEntity`) untuk identitas siswa, sesi aktif, dan riwayat lokal
  - **DataStore Preferences** untuk status panduan dan preferensi sesi
- **Keamanan Perangkat:** `DeviceSecurityInspector` menggunakan `DevicePolicyManager` & `ActivityManager` untuk mendeteksi status Device Owner, Lock Task Mode, dan ketersediaan Screen Pinning secara jujur

---

## Fitur Utama
1. **Halaman Utama (Beranda Siswa):**
   - Logo Exam Jitu, identitas **EXAM JITU — SMK 17 AGUSTUS 1945 SEMARANG**, tagline, dan slogan *Smart • Secure • Simple*
   - Kartu **Status Keamanan Perangkat** aktual (Device Owner / Lock Task / Screen Pinning / Perangkat Pribadi)
   - Ringkasan **Identitas Siswa Aktif** & banner pemulihan sesi aman
   - Tombol aksi **Pindai QR Ujian**, **Riwayat Ujian**, **Mulai Ujian**, dan **Panduan**
2. **Pemindai QR & Konfirmasi Sesi:**
   - Pemindai QR (`CameraX` + `ML Kit`) dengan dukungan format terenkripsi `S1` (ECDH P-256, HKDF-SHA256, AES-256-GCM, Key ID `A1`), `SNX1`, dan `|EG|`
   - Validasi domain resmi Google Forms & Microsoft Forms serta hashing SHA-256 pada kode keluar
3. **Secure Exam Browser, Timer & Pengamanan:**
   - `WebView` internal tanpa address bar/eksternal browser, kontrol domain, indikator online/offline, dan pembatasan tombol Back
   - Timer hitung mundur persisten, verifikasi kode keluar guru dengan batas percobaan/cooldown, dan pemulihan sesi
4. **Riwayat Ujian & Ekspor Laporan:**
   - Pencatatan riwayat sesi dan kronologi aktivitas lokal beserta ekspor laporan PDF & CSV

---

## Build & Pengujian di GitHub (GitHub Actions)

Repositori ini dilengkapi workflow **`.github/workflows/android-ci.yml`** agar aplikasi langsung bisa di-build dan diuji di GitHub:

1. Push proyek ini ke repositori GitHub Anda (branch `main` atau `master`), atau jalankan manual lewat tab **Actions** -> **Android CI (Exam Jitu)** -> **Run workflow**.
2. Workflow akan otomatis:
   - Menyiapkan JDK 21, Android SDK 36.1, dan Gradle `9.3.1`
   - Mendekode `debug.keystore.base64` menjadi `debug.keystore` untuk penandatanganan `debugConfig`
   - Menjalankan seluruh unit test & Robolectric UI test (`gradle :app:testDebugUnitTest`)
   - Membangun APK pengujian (`gradle :app:assembleDebug`)
3. Setelah workflow selesai, buka hasil run di tab **Actions** lalu unduh **`ExamJitu-debug-apk`** pada bagian **Artifacts** untuk diinstal ke perangkat Android.

---

## Build Lokal (Menggunakan Gradle)

Jika `debug.keystore` belum tersedia di root proyek (karena diabaikan di `.gitignore`), buat terlebih dahulu dari `debug.keystore.base64`:
```bash
tr -d '\r\n' < debug.keystore.base64 | base64 -d > debug.keystore
```

### Kompilasi Debug APK
```bash
gradle :app:assembleDebug
```

### Menjalankan Unit & Robolectric UI Tests
```bash
gradle :app:testDebugUnitTest
```
