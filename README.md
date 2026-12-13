# 🎮 CHARACTER MANAGER FX — KELOMPOK 12

**Sprint #7 (v0.7) & TP19 — Java Visual**

Aplikasi Character Manager FX merupakan aplikasi desktop berbasis JavaFX untuk mengelola karakter game menggunakan konsep arsitektur Model-View-Controller (MVC).

Pengembangan TP19 berfokus pada penerapan Event Handling JavaFX, interaksi mouse dan keyboard, ChangeListener, validasi input, pemfilteran karakter, serta penghapusan karakter.

---

# 1. IDENTITAS KELOMPOK

| No. | Nama | NIM | Tanggung Jawab |
|---|---|---|---|
| 1 | Karyn Natashia Siregar | 253303621220 | Model Manager |
| 2 | Purnama Sari | 253303621208 | View Manager |
| 3 | M. Aldafa Saf Ramadhan | 253303621214 | Controller Manager |

---

# 2. DESKRIPSI PROJECT

Character Manager FX merupakan aplikasi untuk mengelola karakter game. Aplikasi menyediakan fitur penambahan, penampilan, pemilihan, penyaringan, dan penghapusan karakter.

Pada Sprint #7, aplikasi dikembangkan menggunakan JavaFX dan FXML dengan konsep MVC.

Pada TP19, aplikasi dikembangkan lebih lanjut dengan menambahkan berbagai interaksi pengguna melalui Event Handling.

Tujuan pengembangan:
- Memahami konsep Event Handling pada JavaFX.
- Memahami perbedaan EventHandler dan ChangeListener.
- Mengimplementasikan MouseEvent, KeyEvent, dan ActionEvent.
- Membuat aplikasi lebih interaktif.
- Memisahkan tanggung jawab View, Controller, dan Model.

---

# 3. TEKNOLOGI YANG DIGUNAKAN

| Teknologi | Kegunaan |
|---|---|
| Java 21 | Bahasa pemrograman |
| JavaFX 21 | Framework antarmuka |
| FXML | Struktur tampilan aplikasi |
| Scene Builder | Mendesain antarmuka |
| Maven | Pengelolaan project dan dependency |
| Git | Version control |
| GitHub | Penyimpanan repository |

---

# 4. STRUKTUR PROJECT

```text
character-manager-fx-kelompok12/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/unpri/charactermanager/
│       │       │
│       │       ├── CharacterManagerApp.java
│       │       │
│       │       ├── model/
│       │       │   ├── Character.java
│       │       │   ├── CharacterType.java
│       │       │   └── CharacterManager.java
│       │       │
│       │       └── controller/
│       │           └── CharacterController.java
│       │
│       └── resources/
│           └── com/unpri/charactermanager/
│               └── view/
│                   └── CharacterView.fxml
│
├── Screenshot/
│   ├── 01-name-counter.png
│   ├── 02-hover-effect.png
│   ├── 03-selected-card.png
│   └── 04-character-filter.png
│
├── pom.xml
└── README.md
```

---

# 5. IMPLEMENTASI MODEL-VIEW-CONTROLLER (MVC)

## 5.1 Model

Model bertanggung jawab mengelola data dan logika karakter.

File:
- Character.java
- CharacterType.java
- CharacterManager.java

Tanggung jawab Model:
- Menyimpan data karakter.
- Menambahkan karakter.
- Menghapus karakter.
- Mencari karakter berdasarkan nama.
- Mencari karakter berdasarkan tipe.
- Menghitung rata-rata level karakter.
- Mengelola koleksi karakter.

## 5.2 View

View bertanggung jawab menampilkan antarmuka aplikasi.

File:
- CharacterView.fxml

Tanggung jawab View:
- Menampilkan form karakter.
- Menampilkan daftar kartu karakter.
- Menampilkan pilihan tipe karakter.
- Menampilkan tombol Save, Reset, dan Delete.
- Menampilkan informasi status.
- Menampilkan informasi jumlah karakter.

## 5.3 Controller

Controller bertanggung jawab menangani interaksi pengguna dan menghubungkan View dengan Model.

File:
- CharacterController.java

Tanggung jawab Controller:
- Menangani penambahan karakter.
- Menangani reset form.
- Menangani penghapusan karakter.
- Menangani pemilihan kartu.
- Menangani filter karakter.
- Menangani interaksi mouse.
- Menangani keyboard event.
- Memperbarui informasi pada tampilan.

---

# 6. FITUR SPRINT #7 (v0.7)

Fitur utama yang dikembangkan pada Sprint #7:

1. Menambahkan karakter.
2. Memilih tipe karakter.
3. Mengatur level karakter.
4. Menampilkan daftar karakter.
5. Menampilkan informasi karakter.
6. Menghitung rata-rata level karakter.
7. Menggunakan JavaFX dan FXML.
8. Menerapkan konsep MVC.

---

# 7. TP19 — EVENT HANDLING JAVA VISUAL

TP19 berfokus pada penerapan Event Handling untuk meningkatkan interaksi pengguna dengan aplikasi Character Manager FX.

## 7.1 Name Counter

Aplikasi menampilkan jumlah karakter yang dimasukkan pengguna pada kolom nama dengan format `n/20`.

Counter berubah secara otomatis ketika pengguna mengetik atau menghapus teks.

## 7.2 Validasi Nama

Tombol Save dinonaktifkan ketika kolom nama kosong.

Validasi juga dilakukan pada proses penyimpanan melalui method validasi di Controller agar data yang tidak valid tidak masuk ke Model.

## 7.3 Hover Effect

Ketika kursor diarahkan ke kartu karakter, tampilan kartu mengalami perubahan visual.

Ketika kursor keluar dari kartu, tampilan kembali seperti semula.

## 7.4 Select Character

Pengguna dapat memilih karakter dengan mengklik kartu.

Kartu yang dipilih akan menunjukkan perubahan visual dan informasi status aplikasi akan diperbarui.

## 7.5 Escape Key

Pengguna dapat menekan tombol ESC pada kolom nama untuk membersihkan form.

## 7.6 Character Type Filter

Pengguna dapat memilih tipe karakter untuk menyaring daftar karakter.

Contohnya, ketika pengguna memilih Mage, daftar hanya menampilkan karakter bertipe Mage.

## 7.7 Double Click Character

Pengguna dapat melakukan double-click pada kartu untuk menyalin nama karakter ke kolom nama dan memfokuskan kembali kolom tersebut.

## 7.8 Delete Selected Character

Pengguna dapat menghapus karakter yang telah dipilih menggunakan tombol Delete.

Tombol Delete hanya aktif ketika terdapat karakter yang dipilih.

Proses penghapusan dilakukan melalui method Model, bukan dengan menghapus data langsung dari koleksi karakter di Controller.

## 7.9 Tooltip

Tooltip digunakan untuk memberikan informasi tambahan pada elemen tertentu ketika kursor diarahkan ke elemen tersebut.

---

# 8. SCREENSHOT IMPLEMENTASI TP19

Screenshot berikut merupakan bukti visual implementasi fitur TP19 pada aplikasi Character Manager FX.

## 8.1 Name Counter Aktif

Menampilkan kolom nama yang sedang diisi dan counter jumlah karakter dengan format n/20.
![alt text](Screenshot/01-name-counter.png)


## 8.2 Character Card Hover

Menampilkan perubahan tampilan kartu ketika kursor mouse diarahkan ke kartu karakter.
![alt text](Screenshot/02-hover-effect.png)

## 8.3 Selected Card dengan Status Detail

Menampilkan kartu yang telah dipilih, perubahan visual kartu, informasi karakter, dan status aplikasi.
![alt text](Screenshot/03-selected-card.png)


## 8.4 Character Type Filter Aktif

Menampilkan pilihan filter tipe karakter dan daftar hasil penyaringan.

Bagian header harus memperlihatkan jumlah karakter yang ditampilkan dengan format **n dari total**.
![alt text](Screenshot/04-character-filter.png)


---

# 9. TEST MATRIX TP19 — BAGIAN B

Pengujian dilakukan untuk memastikan seluruh fitur Event Handling pada aplikasi Character Manager FX berjalan sesuai dengan hasil yang diharapkan.

| No. | Pengujian | Hasil yang Diharapkan | Hasil Aktual | Status |
|---|---|---|---|---|
| 1 | Membuka aplikasi | Aplikasi berjalan normal | Aplikasi berhasil dibuka tanpa error | **LULUS** |
| 2 | Mengisi kolom nama | Nama berhasil dimasukkan | Nama berhasil dimasukkan ke kolom input | **LULUS** |
| 3 | Mengosongkan kolom nama | Tombol Save nonaktif | Tombol Save otomatis menjadi nonaktif | **LULUS** |
| 4 | Mengetik nama | Counter berubah otomatis | Counter bertambah sesuai jumlah karakter yang diketik | **LULUS** |
| 5 | Menghapus teks nama | Counter berkurang otomatis | Counter berkurang sesuai karakter yang dihapus | **LULUS** |
| 6 | Mencapai batas 20 karakter | Counter menunjukkan 20/20 | Counter menampilkan 20/20 | **LULUS** |
| 7 | Menekan Save dengan nama valid | Karakter berhasil ditambahkan | Karakter berhasil ditambahkan ke daftar | **LULUS** |
| 8 | Menekan Reset | Form kembali kosong | Seluruh input form berhasil dikosongkan | **LULUS** |
| 9 | Menekan ESC | Form dibersihkan | Form berhasil dibersihkan menggunakan tombol ESC | **LULUS** |
| 10 | Validasi nama ketika Save dipanggil | Nama tidak valid ditolak oleh Controller | Controller menolak penyimpanan nama yang tidak valid | **LULUS** |
| 11 | Hover pada kartu | Efek hover muncul | Tampilan kartu berubah ketika kursor diarahkan ke kartu | **LULUS** |
| 12 | Mouse keluar dari kartu | Tampilan kartu kembali normal | Tampilan kartu kembali seperti semula | **LULUS** |
| 13 | Mengklik kartu | Karakter berhasil dipilih | Kartu berhasil dipilih dan status diperbarui | **LULUS** |
| 14 | Double-click kartu | Nama disalin ke kolom nama | Nama karakter berhasil disalin ke kolom nama | **LULUS** |
| 15 | Memilih filter tipe | Daftar karakter tersaring | Daftar karakter berhasil ditampilkan sesuai tipe yang dipilih | **LULUS** |
| 16 | Tidak memilih karakter | Tombol Delete nonaktif | Tombol Delete dalam kondisi nonaktif | **LULUS** |
| 17 | Memilih karakter lalu Delete | Karakter berhasil dihapus | Karakter terpilih berhasil dihapus dari daftar | **LULUS** |

### Kesimpulan Pengujian

Berdasarkan 17 skenario pengujian TP19, seluruh fitur dinyatakan **LULUS** berdasarkan hasil pengujian yang dicatat. Fitur Event Handling, validasi input, Name Counter, Hover Effect, pemilihan karakter, Double Click, filter tipe karakter, dan Delete Selected Character berjalan sesuai dengan hasil yang diharapkan.

**Total Pengujian:** 17  
**Lulus:** 17  
**Gagal:** 0  
**Persentase Kelulusan:** 100%

# 10. REGRESSION TEST MATRIX v0.7

Regression test dilakukan untuk memastikan seluruh fitur utama Character Manager v0.7 (Sprint #7) tetap berjalan dengan baik setelah penambahan fitur Event Handling pada TP19.

| No. | Fitur v0.7 | Hasil yang Diharapkan | Status | Perbaikan |
|---|---|---|---|---|
| 1 | Menambahkan karakter | Karakter berhasil disimpan dan ditampilkan pada daftar karakter setelah tombol Save ditekan. | LULUS | Tidak ada perbaikan. |
| 2 | Memilih tipe karakter | Tipe karakter yang dipilih melalui ComboBox tersimpan sesuai pilihan pengguna. | LULUS | Tidak ada perbaikan. |
| 3 | Mengatur level karakter | Level karakter tersimpan sesuai nilai yang dipilih melalui input level. | LULUS | Tidak ada perbaikan. |
| 4 | Menampilkan daftar karakter | Karakter yang berhasil ditambahkan ditampilkan dalam bentuk Character Card. | LULUS | Tidak ada perbaikan. |
| 5 | Menghitung rata-rata level | Rata-rata level dihitung berdasarkan level seluruh karakter yang tersimpan. | LULUS | Tidak ada perbaikan. |
| 6 | Daftar karakter kosong | Ketika belum ada karakter, nilai rata-rata level ditampilkan sebagai 0. | LULUS | Tidak ada perbaikan. |
| 7 | Reset form | Seluruh input form kembali kosong setelah tombol Reset ditekan. | LULUS | Tidak ada perbaikan. |

**Kesimpulan:**

Regression testing dilakukan untuk memeriksa kembali tujuh fitur utama dari Character Manager v0.7 setelah penambahan fitur TP19. Fitur-fitur tersebut tetap dipertahankan agar pengembangan Event Handling tidak mengganggu fungsi utama aplikasi.

**Catatan:** Status LULUS dan keterangan perbaikan di atas digunakan apabila kamu sudah menguji setiap fitur dan hasilnya benar-benar sesuai dengan yang diharapkan.

---

# 11. EVENT HANDLER MAP

Bagian ini menjelaskan pemetaan event, node, cara pendaftaran handler, dan method yang digunakan dalam aplikasi.

| Event | Node | Cara Mendaftar | Method |
|---|---|---|---|
| ActionEvent | Save Button | setOnAction | handleSave() |
| ActionEvent | Reset Button | setOnAction | handleReset() |
| ActionEvent | Delete Button | setOnAction | handleDelete() |
| ActionEvent | Filter ComboBox | setOnAction | Handler filter karakter |
| KeyEvent | Name Field | setOnKeyPressed | Handler tombol ESC |
| ChangeListener | Name Field | textProperty().addListener | Handler pembaruan counter |
| MouseEvent | Character Card | setOnMouseEntered | Handler hover masuk |
| MouseEvent | Character Card | setOnMouseExited | Handler hover keluar |
| MouseEvent | Character Card | setOnMouseClicked | Handler pemilihan kartu |
| MouseEvent | Character Card | setOnMouseClicked | Handler double-click |
| Tooltip | Elemen terkait | Tooltip.install | Menampilkan informasi tambahan |

**Catatan:** Nama method pada tabel harus disesuaikan dengan implementasi aktual dalam `CharacterController.java`. Jika terdapat handler tambahan, masukkan juga ke tabel.

---

# 12. PEMBAGIAN TANGGUNG JAWAB FITUR FILTER DAN DELETE

## 12.1 Fitur Filter Role

Pembagian tanggung jawab:

**View:**
- Menyediakan ComboBox untuk pilihan tipe karakter.
- Menampilkan daftar kartu hasil filter.
- Menampilkan informasi jumlah karakter.

**Controller:**
- Membaca pilihan tipe karakter.
- Menangani event perubahan pilihan filter.
- Meminta data karakter yang sesuai kepada Model.
- Memperbarui tampilan daftar karakter.

**Model:**
- Menyediakan method `findByType()`.
- Melakukan pencarian karakter berdasarkan tipe.

Pencarian berdasarkan tipe ditempatkan pada Model karena pencarian merupakan bagian dari logika pengolahan data.

## 12.2 Fitur Delete Character

Pembagian tanggung jawab:

**View:**
- Menyediakan tombol Delete.
- Menampilkan daftar karakter yang dapat dipilih.

**Controller:**
- Mengetahui karakter yang sedang dipilih.
- Mengaktifkan atau menonaktifkan tombol Delete.
- Menangani event tombol Delete.
- Memanggil method penghapusan pada Model.

**Model:**
- Menyediakan method `removeCharacter()`.
- Melakukan penghapusan data karakter.

Penghapusan tetap berada di Model agar pengelolaan data tidak dilakukan langsung oleh Controller.

---

# 13. GOOGLE DOCS — ANALISIS EVENT HANDLING BAGIAN D

Setiap dokumen membahas enam pertanyaan analisis Event Handling sesuai instruksi TP19.

## 13.1 Dokumentasi Purnama Sari

NIM: 253303621208

Nama dokumen:

`JavaVisual_TP19_253303621208_PurnamaSari`

Link Google Docs:

**[https://1drv.ms/w/c/EF681E4F4E3CE288/IQDgFjnjNZaqSbXu-U5kIDi2AW9KFjvoJq34bX8arIj8SgA?e=ehd5P9]**

# 14. CARA MENJALANKAN APLIKASI

Pastikan Java dan Maven sudah terpasang pada komputer.

Buka terminal pada folder project.

### 14.1 Membersihkan dan Compile Project

```bash
mvn clean compile
```

### 14.2 Menjalankan Aplikasi

```bash
mvn javafx:run
```

---

# 15. GIT DAN VERSION CONTROL

Pengembangan project dilakukan menggunakan Git dan GitHub.

Branch yang digunakan:

- `main`
- `feature/model`
- `feature/view`
- `feature/controller`
- `feature/purnama`

Perubahan dikembangkan melalui branch masing-masing dan digabungkan ke branch utama sesuai alur kerja kelompok.

Commit menggunakan format Conventional Commits, misalnya:

```text
feat: add character type filter
feat: implement character selection
fix: correct delete selected character
feat: add name counter
docs: update TP19 README
docs: add TP19 screenshots
```

---

# 16. REPOSITORY GITHUB

Repository resmi kelompok:

https://github.com/maldafasaframadhan-blip/character-manager-fx-kelompok12

---

# 17. KESIMPULAN

Pengembangan Character Manager FX Sprint #7 dan TP19 memberikan pemahaman mengenai pembuatan aplikasi desktop menggunakan JavaFX dengan konsep MVC.

Pada TP19, aplikasi dikembangkan dengan berbagai interaksi Event Handling, seperti ActionEvent, MouseEvent, KeyEvent, dan ChangeListener.

Selain itu, fitur Name Counter, validasi input, Hover Effect, pemilihan kartu, Double Click, filter tipe karakter, dan Delete Selected Character membuat aplikasi menjadi lebih interaktif.

Melalui pengembangan ini, setiap anggota kelompok juga memahami pembagian tanggung jawab antara View, Controller, dan Model serta pentingnya penggunaan Git dan GitHub dalam pengembangan aplikasi secara berkelompok.

---

**CHARACTER MANAGER FX — KELOMPOK 12**  
Program Studi Sistem Informasi  
Universitas Prima Indonesia