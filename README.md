# Tugas 2 - Pengembangan Aplikasi Mobile

Repositori ini berisi implementasi **News Feed Simulator** sebagai bagian dari praktikum pertemuan kedua mata kuliah Pengembangan Aplikasi Mobile (IF25-22017). Fokus utama tugas ini adalah penerapan pemrograman asynchronous menggunakan **Kotlin Coroutines** dan **Kotlin Flow**.

---

## Identitas Mahasiswa
* **Nama:** Refi Ikhsanti 
* **NIM:** 123140126
* **Program Studi:** Teknik Informatika

---

## Fitur Utama (News Feed Simulator)
Berdasarkan modul praktikum, aplikasi ini telah mengimplementasikan:

1.  **Asynchronous News Flow**: Mensimulasikan data berita baru yang muncul secara otomatis setiap 2 detik menggunakan `flow { ... }` builder.
2.  **Data Transformation (Operators)**: 
    * **Filtering**: Menyaring berita sehingga hanya menampilkan kategori tertentu (contoh: "ITERA") menggunakan operator `.filter`.
    * **Mapping**: Mengubah judul berita menjadi format UPPERCASE menggunakan operator `.map`.
3.  **State Management (StateFlow)**: Menggunakan `MutableStateFlow` untuk melacak dan menampilkan jumlah berita yang sudah dibaca oleh pengguna secara real-time.
4.  **Structured Concurrency**: Menggunakan `LaunchedEffect` dan `Coroutines` untuk menjalankan proses pengumpulan data (*collecting*) tanpa memblokir UI Thread agar aplikasi tetap responsif.

---

## Screenshot Aplikasi

<img width="1920" height="1080" alt="Screenshot 2026-02-19 224547" src="https://github.com/user-attachments/assets/2704021a-e90b-48c4-a079-ac3b22600973" />

---

## Cara Menjalankan Proyek
1.  Clone repositori ini.
2.  Buka di **Android Studio Ladybug** atau versi terbaru.
3.  Pastikan library `kotlinx-coroutines-core` sudah tersinkronisasi di `build.gradle.kts`.
4.  Pilih konfigurasi `composeApp` untuk Android atau `composeApp [jvm]` untuk Desktop, lalu klik **Run**.
