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

## Dokumen Analisis (Bagian D)

[JavaVisual_TP19_253303621220_KarynNatashiaSiregar](https://docs.google.com/document/d/1kX0RXPm7JedemxsCfAxNHqKBJvqXkNEo/edit?usp=sharing&ouid=113216203787356568782&rtpof=true&sd=true)

## Identitas

- **Nama Lengkap:** Karyn Natashia Siregar
- **NIM:** 253303621220

```

```