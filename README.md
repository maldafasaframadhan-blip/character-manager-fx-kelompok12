# Character Manager — TP19 Sprint #8

Aplikasi desktop JavaFX untuk mengelola karakter menggunakan konsep arsitektur Model-View-Controller (MVC).

## Anggota Kelompok

- KarynNatashiaSiregar — Model Manager
- PurnamaSari — View Manager
- MAldafaSafRamadhan — Controller Manager

## Teknologi

- Java 21
- JavaFX 21
- Maven
- FXML
- Git dan GitHub

## Branch

- `main`
- `feature/model`
- `feature/view`
- `feature/controller`
- `feature/tp19-sprint-8`

## Cara Menjalankan

```bash
mvn clean javafx:run
```

---

# TP19 — Character Manager Sprint #8

## A. Implementasi Event Handling

### 1. Name Counter

Menggunakan `ChangeListener` pada `nameField.textProperty()` untuk memperbarui penghitung karakter dengan format `n/20`.

- Maksimal 20 karakter.
- Tombol Save nonaktif ketika nama kosong.
- Pesan error dibersihkan ketika pengguna mulai mengetik.

### 2. Hover dan Selection

Kartu karakter menggunakan event:

- `setOnMouseEntered()` untuk efek hover.
- `setOnMouseExited()` untuk mengembalikan tampilan kartu.
- `setOnMouseClicked()` untuk memilih atau membatalkan pilihan kartu.

Warna kartu yang sedang dipilih tetap dipertahankan ketika pointer diarahkan ke kartu.

### 3. Keyboard Event

Tombol ESC pada kolom nama digunakan untuk mengosongkan form melalui `handleNameKey()`.

### 4. Filter Karakter

Filter menggunakan `filterCombo` dan metode `findByType()` dari Model.

Header menampilkan jumlah karakter yang sedang ditampilkan dibandingkan total karakter.

### 5. Delete Character

Tombol Delete hanya aktif ketika kartu dipilih. Penghapusan dilakukan melalui metode `removeCharacter()` pada Model.

### 6. Custom Behavior

Fitur double click pada kartu karakter digunakan untuk menyalin nama karakter ke kolom Name dan memberikan fokus pada kolom tersebut.

Konsep event yang digunakan adalah MouseEvent dengan pemeriksaan jumlah klik (`getClickCount()`).

## B. Dokumentasi Pengujian

### 1. Tabel Pengujian

| No. | Aksi Pengujian | Hasil yang Diharapkan | Hasil Aktual |
|---|---|---|---|
| 1 | Mengetik nama Naruto | Counter menunjukkan 6/20 | Berhasil |
| 2 | Mengosongkan nama | Tombol Save nonaktif | Berhasil |
| 3 | Menekan ESC | Form kembali kosong | Berhasil |
| 4 | Mengarahkan mouse ke kartu | Warna kartu berubah | Berhasil |
| 5 | Keluar dari area kartu | Warna kembali normal | Belum diverifikasi |
| 6 | Klik kartu karakter | Kartu terpilih | Berhasil |
| 7 | Klik kartu terpilih | Pilihan dibatalkan | Berhasil |
| 8 | Memilih filter MAGE | Hanya karakter MAGE tampil | Berhasil |
| 9 | Mengubah filter ke Semua | Semua karakter tampil | Belum diverifikasi |
| 10 | Double click kartu | Nama masuk ke kolom Name | Berhasil |
| 11 | Memilih kartu | Tombol Delete aktif | Berhasil |
| 12 | Menghapus karakter | Karakter terhapus dari daftar | Berhasil |
| 13 | Menyimpan karakter valid | Karakter baru ditambahkan | Berhasil |
| 14 | Menyimpan nama kosong | Karakter tidak ditambahkan | Belum diverifikasi |
| 15 | Menghapus tanpa memilih kartu | Tombol Delete nonaktif | Belum diverifikasi |

### 2. Regression Test v0.7

| Fitur | Hasil Pengujian |
|---|---|
| Validasi nama karakter | Belum diverifikasi |
| Validasi level 1–99 | Belum diverifikasi |
| Pemilihan tipe karakter | Berhasil |
| Penambahan karakter | Berhasil |
| Perhitungan rata-rata level | Belum diverifikasi |

### 3. Handler Map

| Event | Node | Registrasi | Method |
|---|---|---|---|
| ActionEvent | saveButton | FXML onAction | handleSave |
| ActionEvent | resetButton | FXML onAction | handleReset |
| ActionEvent | nameField | FXML onAction | handleSave |
| KeyEvent | nameField | FXML onKeyPressed | handleNameKey |
| ChangeListener | nameField | textProperty listener | Listener di initialize |
| ActionEvent | filterCombo | setOnAction | handleFilter |
| MouseEvent | Character Card | setOnMouseEntered | Hover handler |
| MouseEvent | Character Card | setOnMouseExited | Exit handler |
| MouseEvent | Character Card | setOnMouseClicked | handleCardClick |
| ActionEvent | deleteButton | FXML onAction | handleDelete |

## C. Screenshot Implementasi

Screenshot yang dilampirkan:

1. Name Counter aktif. 
![alt text](screenshoot/01-name-counter.png)

2. Hover pada kartu karakter.
![alt text](screenshoot/02-card-hover.png)

3. Kartu karakter terpilih dan detail status.
![alt text](screenshoot/03-card-selected.png)

4. Filter aktif dengan header jumlah karakter.
![alt text](screenshoot/04-filter-active.png)

## D. Analisis Event Handling

Dokumen analisis Google Docs:

**Link:** (https://docs.google.com/document/d/17Cum4-gUlk1ePZh32bCNCYhjPmXcs20tmLnghqQ2P10/edit?usp=sharing)

## E. Riwayat Pengembangan

Pengembangan TP19 dilakukan pada branch `feature/tp19-sprint-8`.

Commit awal:

- `0f576db` — feat(view): add TP19 event handling controls
- `c622a04` — feat(controller): implement TP19 event handling and filtering

---

**Catatan:** Hasil pengujian yang masih bertanda "Belum diverifikasi" harus diuji sebelum laporan akhir dikumpulkan.