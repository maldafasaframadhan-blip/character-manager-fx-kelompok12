# Character Manager v0.7 — Tim MVC

Aplikasi pengelolaan karakter RPG berbasis JavaFX yang dikembangkan menggunakan arsitektur Model-View-Controller (MVC).

Proyek ini merupakan pengembangan dari Character Manager v0.6 berbasis Swing menjadi Character Manager v0.7 berbasis JavaFX dan FXML.

## 1. Anggota Kelompok

| Nama | Peran | Branch |
|---|---|---|
| Karyn Natashia Siregar | Model Manager | `feature/model` |
| Purnama Sari | View Manager | `feature/view` |
| M. Aldafa Saf Ramadhan | Controller Manager | `feature/controller` |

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

### Dokumentasi Review

Bukti review: [Masukkan bukti atau link review].

## 13. Dokumentasi Tugas Individu dan Kelompok

| Keterangan | Anggota | Dokumentasi |
|---|---|---|
| Gabungan Kelompok | Semua Anggota | [Dokumentasi Gabungan](https://1drv.ms/w/c/EF681E4F4E3CE288/IQANAL5MeEs5SbUkECCbRYoOAY4usUAdMhwSX5c2_SFFxYE?e=L2Dyrc) |
| Individu | Karyn Natashia Siregar | [Dokumentasi Karyn](https://1drv.ms/w/c/EF681E4F4E3CE288/IQAt9go0az6EQbe7lMz2K0GuASzfH6Y45cIut45pyWXKUOU?e=sVnmZU) |
| Individu | Purnama Sari | [Dokumentasi Purnama](https://1drv.ms/w/c/EF681E4F4E3CE288/IQCNtJHF-lS4TIsJ4jH1cBJmAVqMQN8Z39cyI024CJm7Pjk?e=fANdKt) |
| Individu | M. Aldafa Saf Ramadhan | [Dokumentasi Aldafa](https://1drv.ms/w/c/EF681E4F4E3CE288/IQDmU-IrrBBtSIA3Qaw07y9zAQa4D15EyUP7JmDWgx7yY1A?e=ctaPjB) |

## 14. Kesimpulan

Character Manager v0.7 merupakan pengembangan aplikasi pengelolaan karakter RPG dari versi sebelumnya yang menggunakan Java Swing menjadi JavaFX dengan FXML dan arsitektur MVC.

Melalui proyek ini, setiap anggota kelompok mempelajari pembagian tanggung jawab Model, View, dan Controller, penggunaan Maven, pengelolaan kode menggunakan Git dan GitHub, serta proses integrasi melalui Pull Request dan Code Review.

========================================================================================================================================================================

# TP19 - Character Manager Sprint #8 (Event Handling)

## Deskripsi

Pada TP19 dilakukan pengembangan Character Manager v0.8 dengan menambahkan berbagai event handling pada JavaFX. Implementasi meliputi MouseEvent, KeyEvent, ChangeListener, ActionEvent, serta penerapan prinsip MVC agar aturan bisnis tetap berada pada Model.

---

## Screenshot

### 1. Counter Nama Aktif

![Counter Nama](screenshot_pribadi/TP19/tp19_counter_nama.png)

Keterangan:
- Counter nama berubah secara real-time sesuai panjang teks.
- Tombol Save aktif hanya ketika nama tidak kosong.

### 2. Hover Card

![Hover Card](screenshot_pribadi/TP19/tp19_hover_card.png)

Keterangan:
- Kartu berubah warna saat pointer berada di atas kartu.
- Menggunakan MouseEvent (setOnMouseEntered dan setOnMouseExited).

### 3. Card Terpilih

![Card Selected](screenshot_pribadi/TP19/tp19_card_selected.png)

Keterangan:
- Kartu yang dipilih berubah warna.
- Status bar menampilkan informasi karakter yang dipilih.

### 4. Filter Role

![Filter Role](screenshot_pribadi/TP19/tp19_filter_role.png)

Keterangan:
- Daftar karakter dapat difilter berdasarkan role.
- Menggunakan ComboBox dan ActionEvent.

---

## Fitur yang Diimplementasikan

### Event Handling

| Fitur | Event |
|---------|---------|
| Save Character | ActionEvent |
| Filter Role | ActionEvent |
| Esc Shortcut | KeyEvent |
| Hover Card | MouseEvent |
| Select Card | MouseEvent |
| Double Click Card | MouseEvent |
| Delete Character | ActionEvent |
| Name Counter | ChangeListener |

---

## Mini Challenge

### 1. Double Click Card

Fitur:
- Klik ganda pada kartu karakter.
- Nama karakter otomatis disalin ke kolom Character Name.
- Fokus berpindah ke TextField.

Event:
- MouseEvent

Lapisan:
- View: Kartu karakter
- Controller: Menangani klik ganda
- Model: Tidak terlibat

---

### 2. Delete Character

Fitur:
- Tombol Delete aktif hanya ketika karakter dipilih.
- Penghapusan dilakukan melalui Model menggunakan removeCharacter().

Lapisan:
- View: Tombol Delete
- Controller: Mengatur event dan refresh tampilan
- Model: removeCharacter()

---

### 3. Fitur Tambahan

Fitur:
- Menampilkan pesan "Belum ada karakter. Silakan tambahkan karakter baru." ketika daftar kosong.

Lapisan:
- View: Label informasi
- Controller: Menentukan kapan pesan ditampilkan
- Model: Menyediakan data karakter

---

## Tabel Uji TP19

| No | Aksi | Hasil Diharapkan | Hasil Nyata | Konsep Event |
|----|-------|-----------------|-------------|--------------|
| 1 | Hover kartu | Warna berubah saat pointer masuk | Berhasil | MouseEvent |
| 2 | Mouse keluar kartu | Warna kembali normal | Berhasil | MouseEvent |
| 3 | Klik kartu | Kartu terpilih | Berhasil | MouseEvent |
| 4 | Klik kartu yang sama | Pilihan dibatalkan | Berhasil | MouseEvent |
| 5 | Klik kartu lain | Pilihan berpindah | Berhasil | MouseEvent |
| 6 | Hover kartu terpilih | Tetap berwarna ungu | Berhasil | MouseEvent |
| 7 | Ketik nama | Counter bertambah | Berhasil | ChangeListener |
| 8 | Hapus nama | Counter kembali 0/20 | Berhasil | ChangeListener |
| 9 | Nama kosong | Tombol Save nonaktif | Berhasil | ChangeListener |
| 10 | Tekan Esc | Form direset | Berhasil | KeyEvent |
| 11 | Filter MAGE | Hanya karakter MAGE tampil | Berhasil | ActionEvent |
| 12 | Filter WARRIOR | Hanya karakter WARRIOR tampil | Berhasil | ActionEvent |
| 13 | Double click kartu | Nama masuk ke TextField | Berhasil | MouseEvent |
| 14 | Klik Delete | Karakter terhapus | Berhasil | ActionEvent |
| 15 | Semua karakter dihapus | Pesan daftar kosong tampil | Berhasil | UI Update |

---

## Hasil Regresi TP16 (Sprint 7)

| Pengujian | Status |
|-----------|---------|
| Nama kosong | Lulus |
| Nama duplikat | Lulus |
| Nama tidak valid | Lulus |
| Level kosong | Lulus |
| Level bukan angka | Lulus |
| Level di luar rentang | Lulus |
| Add Character | Lulus |
| Reset Form | Lulus |
| Statistik Karakter | Lulus |
| Refresh List | Lulus |

Tidak ditemukan regresi yang mengganggu fitur Sprint 7 setelah implementasi Sprint 8.

---

## Peta Handler

| Event | Node | Cara Mendaftar | Method |
|---------|---------|---------|---------|
| ActionEvent | saveButton | FXML onAction | handleSave() |
| ActionEvent | resetButton | FXML onAction | handleReset() |
| ActionEvent | deleteButton | FXML onAction | handleDelete() |
| ActionEvent | filterCombo | FXML onAction | handleFilter() |
| KeyEvent | nameField | FXML onKeyPressed | handleNameKey() |
| MouseEvent | Character Card | setOnMouseEntered | Hover Handler |
| MouseEvent | Character Card | setOnMouseExited | Hover Handler |
| MouseEvent | Character Card | setOnMouseClicked | Selection Handler |
| ChangeListener | nameField.textProperty() | addListener() | Counter Update |

---

## Struktur Folder
```text
character-manager-fx-kelompok12/
│
├── screenshot/
│   ├── Pemeriksaan_Model.png
│   ├── Tampilan_Awal.png
│   ├── Tampilan_Daftar_Karakter.png
│   ├── Tampilan_Scene_Builder.png
│   └── Tampilan_Validasi.png
│
├── screenshot_pribadi/
│   └── TP19/
│       ├── tp19_card_selected.png
│       ├── tp19_counter_nama.png
│       ├── tp19_filter_role.png
│       └── tp19_hover_card.png
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── unpri/
│   │   │           └── charactermanager/
│   │   │               ├── controller/
│   │   │               │   └── CharacterController.java
│   │   │               │
│   │   │               ├── model/
│   │   │               │   ├── Character.java
│   │   │               │   ├── CharacterManager.java
│   │   │               │   └── CharacterType.java
│   │   │               │
│   │   │               └── CharacterManagerApp.java
│   │   │
│   │   └── resources/
│   │       └── com/
│   │           └── unpri/
│   │               └── charactermanager/
│   │                   └── CharacterView.fxml
│   │
│   └── test/
│       └── java/
│           └── com/
│               └── unpri/
│                   └── charactermanager/
│                       └── ModelCheck.java
│
├── target/
│   ├── classes/
│   ├── generated-sources/
│   ├── maven-status/
│   └── test-classes/
│
├── .gitignore
├── CONTRACT.md
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## Google Docs

Link Google Docs TP19: [https://1drv.ms/w/c/3F04BCD0705D5ACD/IQDq-4ZCBHefSI3StbrU_oYzAfZHjlj1lmVMWlAaPk0gsss?e=9PsrCC]

```

```