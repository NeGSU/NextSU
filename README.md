# NextSU

Kernel manager yang dibangun dari nol oleh SenzaProject.

## Status

**Fase 1 — Manager UI.** Semua kode di `manager/` ditulis orisinal untuk NextSU:
tidak ada file yang disalin dari project lain. Saat ini backend masih berupa
`NextSuRepository` dengan state kosong di memori (lihat komentar di dalamnya),
jadi aplikasi bisa dibuka dan dinavigasi tapi belum bicara ke daemon atau
driver kernel mana pun.

Layar yang sudah ada:

- **Home** — status daemon/kernel (`NextSuRepository.daemonStatus`).
- **Superuser** — daftar app dengan toggle izin root & umount modul.
- **Modules** — daftar modul terpasang dengan toggle aktif/nonaktif.
- **Settings** — placeholder (bahasa, cek update, tentang).

## Fase berikutnya

1. **ksud** (Rust) — daemon yang menggantikan isi `NextSuRepository` dengan
   komunikasi nyata (socket lokal) ke proses daemon: baca allowlist, kirim
   perintah grant/revoke, flash modul.
2. **Kernel driver** — modul yang di-hook ksud untuk benar-benar menaikkan
   privilige proses yang di-allow.

## Build manager (saat sudah ada Android Studio / Gradle)

```bash
cd manager
gradle wrapper          # sekali saja, generate gradlew + gradle-wrapper.jar
./gradlew assembleDebug
```

Butuh JDK 17+, Android SDK (compileSdk 35), dan koneksi ke Google/Maven
repository untuk dependensi AndroidX & Compose.

## Struktur

```
manager/
  settings.gradle.kts
  build.gradle.kts
  app/
    build.gradle.kts
    src/main/
      AndroidManifest.xml
      java/com/senzaproject/nextsu/
        NextSUApplication.kt
        model/NextSuModels.kt
        data/NextSuRepository.kt
        ui/
          MainActivity.kt
          NextSuDestination.kt
          theme/   (Color.kt, Type.kt, Theme.kt)
          component/InfoCard.kt
          screen/  (Home, SuperUser, Modules, Settings)
      res/
        values/strings.xml, colors.xml, themes.xml
        values-night/themes.xml
        drawable/ic_launcher_foreground.xml
        mipmap-anydpi-v26/ic_launcher.xml
```

## Lisensi

Belum ditentukan untuk kode orisinal ini — isi sebelum publikasi (mis. GPL-3.0
atau MIT), karena ini bukan turunan dari project berlisensi lain.
