# Tugas Minggu 6 PAM - News Reader & Notes App

Repositori ini berisi proyek pengerjaan Tugas Minggu 6 untuk mata kuliah Pengembangan Aplikasi Mobile (PAM). Proyek ini dibangun menggunakan **Compose Multiplatform** dan merupakan hasil pengembangan dari tugas minggu sebelumnya, dengan penambahan fitur utama yaitu **News Reader** yang mengambil data berita secara *real-time* dari REST API.

## Identitas Mahasiswa
* **Nama**: Louis Hutabarat
* **NIM**: 123140052

---

##  Deskripsi Aplikasi
Aplikasi ini adalah penggabungan dari aplikasi manajemen catatan (Notes) dan pembaca berita (News Reader) dalam satu *platform* yang terintegrasi menggunakan *Bottom Navigation Bar*. Aplikasi mengimplementasikan pola arsitektur MVM/MVVM dan menggunakan **Ktor Client** untuk melakukan *HTTP request* ke *endpoint* API.

##  Fitur Utama (Pembaruan Minggu 6)
1. **News List Screen**: Menampilkan daftar berita teknologi terkini dari US yang diambil dari `saurav.tech/NewsAPI`.
2. **News Detail Screen**: Menampilkan detail berita yang dipilih pengguna melalui mekanisme *state management* yang efisien.
3. **Pull-to-Refresh / State Handling**: Menggunakan `StateFlow` dan `ViewModel` untuk menangani kondisi *Loading*, *Success*, dan *Error* saat mengambil data dari internet.
4. **Bottom Navigation Integration**: Navigasi mulus antara halaman News, Notes, Favorites, dan Profile.

##  Teknologi yang Digunakan
* **UI Framework**: Compose Multiplatform (Jetpack Compose)
* **Networking**: Ktor Client (`io.ktor:ktor-client-core`, `ktor-client-content-negotiation`)
* **Serialization**: `kotlinx.serialization.json`
* **Architecture Component**: ViewModel (`lifecycle-viewmodel-compose`)
* **Navigation**: Navigation Compose (`androidx.navigation:navigation-compose`)
* **Image Loading**: Kamel Image (Asynchronous Image Loading)

---

##  Dokumentasi (Screenshot)

| Halaman News List | Halaman News Detail |
| :---: | :---: | 
| ![News List](https://github.com/user-attachments/assets/e1db0f70-193e-45df-aeed-9f88ce195744
) | ![News Detail](https://github.com/user-attachments/assets/e2b69789-b8b2-4093-87a6-c0a54e05f506
) | 

---

##  Link Tambahan
* **Link Google Drive (APK/Dokumentasi)**: [Klik di sini untuk mengakses](https://drive.google.com/drive/folders/1A2lBZcdC_pJts3uBErPaDCw8ms_HZ_VJ?usp=sharing)
