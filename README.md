# TP19 — Event Handling JavaFX

## 1. Deskripsi TP19

Pada TP19, aplikasi Character Manager dikembangkan dengan menerapkan konsep Event Handling pada JavaFX. Pengembangan ini melanjutkan aplikasi dari Sprint #7 (v0.7).

Fitur yang berhasil diimplementasikan:
- Name counter yang menghitung jumlah karakter secara langsung.
- Tombol Save otomatis nonaktif ketika nama masih kosong.
- Pesan error terhapus ketika pengguna mulai mengetik kembali.
- Efek hover pada kartu karakter.
- Pemilihan dan pembatalan pemilihan kartu.
- Filter karakter berdasarkan tipe menggunakan Model `findByType()`.
- Reset form menggunakan tombol Escape.
- Double-click kartu untuk menyalin nama karakter ke form.
- Tombol Delete untuk menghapus karakter melalui Model `removeCharacter()`.
- Tooltip pada kartu untuk memberikan petunjuk penggunaan fitur double-click.

## 2. Screenshot Hasil Implementasi

### 2.1 Name Counter

Menampilkan jumlah karakter yang diketik pada kolom nama secara langsung.

![alt text](Screenshot/01-name-counter.png)

### 2.2 Hover Effect

Menampilkan perubahan tampilan kartu ketika kursor diarahkan ke kartu karakter.

![alt text](Screenshot/02-hover-effect.png)


### 2.3 Selected Card

Menampilkan kartu karakter yang dipilih dan informasi statusnya.
![alt text](Screenshot/03-selected-card.png)


### 2.4 Character Filter

Menampilkan hasil filter karakter berdasarkan tipe beserta jumlah karakter yang ditampilkan dari total karakter.

![alt text](Screenshot/04-character-filter.png)

### 2.5 Double-Click Character

Menampilkan proses memasukkan nama karakter ke kolom nama melalui double-click pada kartu.

![alt text](Screenshot/05-double-click.png)

### 2.6 Delete Character

Menampilkan proses penghapusan karakter yang sudah dipilih melalui tombol Delete.
![alt text](Screenshot/06-delete.png)

### 2.7 Escape Reset

Menampilkan kondisi form setelah pengguna menekan tombol Escape.

![alt text](Screenshot/07-escape-reset.png)

### 2.8 Tooltip

Menampilkan petunjuk penggunaan ketika kursor diarahkan ke kartu karakter.

![alt text](Screenshot/08-tooltip.png)

## 3. Test Matrix TP19

Seluruh pengujian fitur TP19 telah dilakukan dan berhasil.

| No. | Pengujian | Hasil yang Diharapkan | Hasil Aktual | Status |
|---|---|---|---|---|
| 1 | Membuka aplikasi | Aplikasi berjalan normal | Aplikasi berjalan normal | Lulus |
| 2 | Mengetik nama karakter | Counter berubah secara langsung | Counter berubah secara langsung | Lulus |
| 3 | Mengosongkan nama | Tombol Save menjadi nonaktif | Tombol Save menjadi nonaktif | Lulus |
| 4 | Mengetik nama setelah muncul pesan error | Pesan error terhapus | Pesan error terhapus | Lulus |
| 5 | Mengarahkan kursor ke kartu | Kartu menampilkan efek hover | Efek hover berjalan | Lulus |
| 6 | Mengarahkan kursor keluar kartu | Tampilan kartu kembali normal | Tampilan kartu kembali normal | Lulus |
| 7 | Mengklik kartu | Kartu terpilih | Kartu berhasil dipilih | Lulus |
| 8 | Mengklik kartu yang sama | Pilihan kartu dibatalkan | Pilihan kartu berhasil dibatalkan | Lulus |
| 9 | Menekan Escape pada kolom nama | Form dikosongkan | Form berhasil dikosongkan | Lulus |
| 10 | Menyimpan nama kosong | Data tidak disimpan | Data tidak disimpan | Lulus |
| 11 | Memilih filter tipe karakter | Daftar karakter sesuai tipe | Daftar karakter sesuai tipe | Lulus |
| 12 | Menggunakan filter All Types | Semua karakter ditampilkan | Semua karakter ditampilkan | Lulus |
| 13 | Double-click kartu | Nama karakter masuk ke kolom nama | Nama berhasil disalin ke form | Lulus |
| 14 | Memilih kartu dan menekan Delete | Karakter terhapus dari Model | Karakter berhasil dihapus | Lulus |
| 15 | Mengarahkan kursor ke kartu | Tooltip petunjuk double-click muncul | Tooltip berhasil ditampilkan | Lulus |

## 4. Regression Test v0.7

Pengujian regresi dilakukan untuk memastikan fitur dari Sprint #7 tetap berjalan setelah penambahan fitur TP19.

| No. | Fitur v0.7 | Hasil yang Diharapkan | Hasil Aktual | Status |
|---|---|---|---|---|
| 1 | Menambahkan karakter | Karakter berhasil ditambahkan | Karakter berhasil ditambahkan | Lulus |
| 2 | Memilih tipe karakter | Tipe karakter dapat dipilih | Tipe berhasil dipilih | Lulus |
| 3 | Mengatur level karakter | Level dapat diatur | Level berhasil diatur | Lulus |
| 4 | Menampilkan daftar karakter | Karakter tampil pada daftar | Karakter berhasil ditampilkan | Lulus |
| 5 | Menghitung rata-rata level | Rata-rata level ditampilkan dengan benar | Rata-rata ditampilkan dengan benar | Lulus |
| 6 | Rata-rata ketika daftar kosong | Nilai rata-rata menunjukkan 0 | Nilai rata-rata menunjukkan 0 | Lulus |
| 7 | Reset form | Semua input kembali kosong | Semua input berhasil dikosongkan | Lulus |

## 5. Handler Map

Tabel berikut menjelaskan hubungan event, node, metode registrasi, dan handler yang digunakan dalam aplikasi.

| Event | Node | Metode Registrasi | Handler |
|---|---|---|---|
| ActionEvent | saveButton | FXML onAction | handleSave |
| ActionEvent | resetButton | FXML onAction | handleReset |
| ActionEvent | deleteButton | FXML onAction | handleDelete |
| ActionEvent | filterCombo | FXML onAction | handleFilter |
| ActionEvent | nameField | FXML onAction | handleSave |
| KeyEvent | nameField | FXML onKeyPressed | handleNameKey |
| MouseEvent | Character Card | setOnMouseEntered | Hover Handler |
| MouseEvent | Character Card | setOnMouseExited | Hover Handler |
| MouseEvent | Character Card | setOnMouseClicked | Selection dan Double-Click Handler |
| ChangeListener | nameField.textProperty | addListener | Name Counter Listener |

## 6. Mini-Challenge — Tooltip pada Character Card

Mini-Challenge yang diterapkan adalah penambahan Tooltip pada setiap kartu karakter.

Tooltip memberikan informasi kepada pengguna bahwa kartu karakter dapat di-double-click untuk menyalin nama karakter ke kolom input.

**Cara kerja:**
1. Pengguna mengarahkan kursor ke kartu karakter.
2. Tooltip muncul dan memberikan petunjuk penggunaan.
3. Pengguna melakukan double-click pada kartu.
4. Nama karakter otomatis dimasukkan ke kolom nama.
5. Kolom nama mendapatkan fokus sehingga pengguna dapat melanjutkan pengeditan.

**Event dan komponen yang digunakan:**
- Komponen: Character Card.
- Event: MouseEvent.
- Mekanisme: Tooltip dan `setOnMouseClicked`.
- Controller bertanggung jawab menangani interaksi kartu dengan pengguna.

**Hasil:** Tooltip berhasil ditampilkan dan fitur double-click berhasil menyalin nama karakter ke form.

## 7. Java Visual — Analisis Event Handling (Bagian D)

Dokumentasi analisis Event Handling JavaFX untuk memenuhi Bagian D tugas TP19 dapat diakses melalui tautan berikut:

**Google Docs:**

[JavaVisual_TP19_253303621208_Purnama_Sari](https://docs.google.com/document/d/1jCCG5QvwRuQlNngDNgR11YGM7qvURbeKLTkcROQq5A8/edit?usp=sharing)

## 8. Kesimpulan

Pada TP19, aplikasi Character Manager berhasil dikembangkan dengan menerapkan Event Handling pada JavaFX. Fitur yang ditambahkan meliputi penggunaan ActionEvent, MouseEvent, KeyEvent, dan ChangeListener.

Seluruh pengujian TP19 dan regression test v0.7 berhasil dilakukan. Pengembangan ini membuat aplikasi lebih interaktif dan responsif serta tetap mempertahankan konsep Model-View-Controller (MVC).