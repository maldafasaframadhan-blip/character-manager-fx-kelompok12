# Character Manager v0.7 — Tim MVC

Aplikasi pengelolaan karakter RPG berbasis JavaFX yang dikembangkan menggunakan arsitektur Model-View-Controller (MVC).

Proyek ini merupakan pengembangan dari Character Manager v0.6 berbasis Swing menjadi Character Manager v0.7 berbasis JavaFX dan FXML.

## 1. Anggota dan Peran Kelompok

| Nama | NIM | Peran | Username GitHub | Branch |
|---|---|---|---|---|
| Karyn Natashia Siregar | 253303621220 | Model Manager | siregarkarin8 | `feature/model` |
| Purnama Sari | 253303621208 | View Manager | PurnamaSari2526-dp | `feature/view` |
| M. Aldafa Saf Ramadhan | 253303621214 | Controller Manager | maldafasaframadhan-blip | `feature/controller` |

## 2. Teknologi yang Digunakan

- Java 21
- JavaFX 21
- FXML
- Scene Builder
- Maven
- Git dan GitHub
- Visual Studio Code

## 3. Fitur Aplikasi

Aplikasi Character Manager v0.7 memiliki fitur:

1. Menambahkan karakter RPG.
2. Memilih tipe karakter.
3. Mengatur level karakter.
4. Melakukan validasi input.
5. Mencegah penambahan nama karakter duplikat.
6. Menampilkan daftar karakter.
7. Menghitung jumlah karakter.
8. Menghitung rata-rata level karakter.
9. Menghapus input melalui tombol Reset.
10. Memfilter karakter berdasarkan tipe MAGE.
11. Menampilkan pesan ketika daftar karakter kosong.

## 4. Struktur Proyek

Struktur folder proyek Character Manager v0.7 adalah sebagai berikut:

```text
character-manager-fx-kelompok12/
│
├── .mvn/
│   └── wrapper/
│       └── maven-wrapper.properties
│
├── screenshot/
│   ├── Tampilan_Awal.png
│   ├── Tampilan_Daftar_Karakter.png
│   ├── Tampilan_Scene_Builder.png
│   └── Tampilan_Validasi.png
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/unpri/charactermanager/
│   │   │       ├── controller/
│   │   │       │   └── CharacterController.java
│   │   │       │
│   │   │       ├── model/
│   │   │       │   ├── Character.java
│   │   │       │   ├── CharacterManager.java
│   │   │       │   └── CharacterType.java
│   │   │       │
│   │   │       └── CharacterManagerApp.java
│   │   │
│   │   └── resources/
│   │       └── com/unpri/charactermanager/view/
│   │           └── CharacterView.fxml
│   │
│   └── test/
│       └── java/
│           └── com/unpri/charactermanager/
│               └── ModelCheck.java
│
├── .gitignore
├── CONTRACT.md
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## 5. Arsitektur MVC

Proyek ini menggunakan pola arsitektur Model-View-Controller (MVC).

### Model

Model bertanggung jawab mengelola data dan logika karakter.

File:
- `Character.java`
- `CharacterType.java`
- `CharacterManager.java`

### View

View bertanggung jawab menampilkan antarmuka aplikasi menggunakan JavaFX dan FXML.

File:
- `CharacterView.fxml`

Tampilan dirancang menggunakan Scene Builder.

### Controller

Controller bertanggung jawab menghubungkan Model dengan View serta mengatur interaksi pengguna.

File:
- `CharacterManagerApp.java`
- `CharacterController.java`

### Alur Kerja MVC

1. Pengguna memasukkan data karakter melalui View.
2. Controller menerima dan memvalidasi input.
3. Controller mengirim data ke Model.
4. Model memproses dan menyimpan data karakter.
5. Controller memperbarui tampilan melalui View.

## 6. Cara Menjalankan Aplikasi

### Persyaratan

Pastikan perangkat sudah memiliki:
- JDK 21
- Maven
- Visual Studio Code atau IDE Java lainnya

### Langkah Menjalankan

1. Clone repository GitHub.
2. Buka folder proyek di Visual Studio Code.
3. Buka terminal pada folder proyek.
4. Jalankan perintah berikut:

```bash
mvn clean compile
mvnw.cmd javafx:run
```

5. Jika proses compile berhasil, jalankan:

```bash
mvn javafx:run
```

## 7. Dokumentasi Tampilan Aplikasi

### Tampilan Awal

![Tampilan awal aplikasi](screenshot/Tampilan_Awal.png)

### Tampilan Daftar Karakter

![Daftar karakter](screenshot/Tampilan_Daftar_Karakter.png)

### Tampilan Validasi

![Validasi](screenshot/Tampilan_Validasi.png)

### Tampilan Scene Builder

![Scene Builder](screenshot/Tampilan_Scene_Builder.png)


## 8. Pengujian Aplikasi

Pengujian dilakukan untuk memastikan fitur dan validasi aplikasi berjalan sesuai kebutuhan. Pengujian mencakup validasi input, penyimpanan karakter, dan interaksi pengguna.

| No. | Skenario Pengujian | Hasil yang Diharapkan | Hasil Aktual | Status |
|---|---|---|---|---|
| 1 | Nama karakter dikosongkan | Sistem menolak penyimpanan dan menampilkan pesan validasi. | Sistem menolak penyimpanan karakter kosong. | Berhasil |
| 2 | Nama karakter kurang dari 3 karakter (`El`) | Sistem menolak penyimpanan. | Karakter `El` berhasil ditambahkan. | Gagal |
| 3 | Nama menggunakan karakter tidak valid | Sistem menolak input nama. | Sistem menolak nama dengan karakter tidak valid. | Berhasil |
| 4 | Memasukkan nama karakter duplikat | Sistem menolak nama yang sudah digunakan. | Sistem menolak penambahan nama karakter duplikat. | Berhasil |
| 5 | Nama memiliki spasi di awal atau akhir | Sistem membersihkan spasi sebelum menyimpan nama. | Spasi di awal dan akhir nama dibersihkan sebelum karakter disimpan. | Berhasil |
| 6 | Level diisi bukan angka | Sistem menolak input level yang tidak valid. | Sistem menolak input level yang bukan angka. | Berhasil |
| 7 | Level diisi `0` | Sistem menolak level di luar rentang 1–99. | Sistem menolak level 0. | Berhasil |
| 8 | Level diisi `100` | Sistem menolak level di luar rentang 1–99. | Sistem menolak level 100. | Berhasil |
| 9 | Memasukkan data karakter valid | Sistem berhasil menyimpan dan menampilkan karakter. | Karakter berhasil disimpan dan ditampilkan pada daftar karakter. | Berhasil |
| 10 | Menekan tombol Enter pada input | Sistem memproses input sesuai fungsi tombol Save. | Tombol Enter berhasil menjalankan proses penyimpanan seperti tombol Save. | Berhasil |

**Ringkasan Hasil Pengujian:**
- Total pengujian: 10 kasus.
- Berhasil: 9 kasus.
- Gagal: 1 kasus.
- Persentase keberhasilan: 90%.

## 9. Pengujian Model

Pengujian Model dilakukan melalui file:

`src/test/java/com/unpri/charactermanager/ModelCheck.java`

Pengujian mencakup:
- Validasi nama karakter.
- Validasi tipe karakter.
- Validasi level.
- Penambahan karakter.
- Pemeriksaan nama duplikat.
- Perhitungan jumlah dan rata-rata level karakter.

## 10. Pemisahan Model dari JavaFX dan Swing

Bagian Model dirancang agar tidak bergantung pada komponen antarmuka.

Model tidak boleh menggunakan import:

```java
import javafx.*;
import javax.swing.*;
```

Pemeriksaan dapat dilakukan menggunakan PowerShell:

```powershell
Get-ChildItem src/main/java/com/unpri/charactermanager/model -Recurse -Filter *.java |
Select-String "javafx\.|javax\.swing"
```

Hasil pemeriksaan menunjukkan bahwa package Model tidak memiliki referensi terhadap JavaFX maupun Java Swing.

![Hasil Pemeriksaan Model](screenshot/Pemeriksaan_Model.png)

## 11. Perbandingan v0.6 dan v0.7

| Aspek | Character Manager v0.6 | Character Manager v0.7 |
|---|---|---|
| Teknologi antarmuka | Java Swing | JavaFX |
| Desain tampilan | Swing Components | FXML |
| Perancangan UI | Kode Java | Scene Builder |
| Arsitektur | Model dan antarmuka sebelumnya | Model-View-Controller |
| Pengelolaan proyek | Versi sebelumnya | Maven dan GitHub |

## 12. Pull Request dan Code Review

Pengembangan dilakukan menggunakan tiga branch:

- `feature/model`
- `feature/view`
- `feature/controller`

Setiap bagian dikembangkan secara terpisah dan diintegrasikan melalui Pull Request menuju `main`.

### Link Pull Request

| Bagian | Pull Request 1 | Pull Request 2 |
|---|---|---|
| Model (Karyn) | [PR Model 1](https://github.com/maldafasaframadhan-blip/character-manager-fx-kelompok12/pull/2) | [PR Model 2](https://github.com/maldafasaframadhan-blip/character-manager-fx-kelompok12/pull/4) |
| View (Purnama) | [PR View 1](https://github.com/maldafasaframadhan-blip/character-manager-fx-kelompok12/pull/3) | [PR View 2](https://github.com/maldafasaframadhan-blip/character-manager-fx-kelompok12/pull/8) |
| Controller (Aldafa) | [PR Controller 1](https://github.com/maldafasaframadhan-blip/character-manager-fx-kelompok12/pull/1) | [PR Controller 2](https://github.com/maldafasaframadhan-blip/character-manager-fx-kelompok12/pull/5) |


## 13. Dokumentasi Tugas Individu dan Kelompok

| Keterangan | Anggota | Dokumentasi |
|---|---|---|
| Gabungan Kelompok | Semua Anggota | [Dokumentasi Gabungan](https://docs.google.com/document/d/1zsB1DSxmoEU321tFJd3hzM-dCVa8aB84jLGz2ApWki0/edit?usp=sharing) |
| Individu | Karyn Natashia Siregar | [Dokumentasi Karyn](https://docs.google.com/document/d/1mIrCRYalbnaLOna63cA488u5i968HiCoG-2e7m22AD0/edit?usp=sharing) |
| Individu | Purnama Sari | [Dokumentasi Purnama](https://docs.google.com/document/d/1aprwhyUdNKxO88_mKEv3FZDkFwgfymhq6yLSD__vgt0/edit?usp=sharing) |
| Individu | M. Aldafa Saf Ramadhan | [Dokumentasi Aldafa](https://docs.google.com/document/d/17kctl7-xM76_iUjfcn4SrU_POXxEImn_6D5DCZ_BKxE/edit?usp=sharing) |

## 14. Kesimpulan

Character Manager v0.7 merupakan pengembangan aplikasi pengelolaan karakter RPG dari versi sebelumnya yang menggunakan Java Swing menjadi JavaFX dengan FXML dan arsitektur MVC.

Melalui proyek ini, setiap anggota kelompok mempelajari pembagian tanggung jawab Model, View, dan Controller, penggunaan Maven, pengelolaan kode menggunakan Git dan GitHub, serta proses integrasi melalui Pull Request dan Code Review.
