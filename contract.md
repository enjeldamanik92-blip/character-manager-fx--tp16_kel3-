# CONTRACT.md
# Character Manager FX v0.7

## 1. Tujuan
Dokumen ini berisi kesepakatan teknis antara anggota kelompok dalam pengembangan aplikasi Character Manager FX menggunakan JavaFX dengan pola arsitektur MVC (Model-View-Controller).

Kesepakatan ini digunakan agar bagian Model, View, dan Controller dapat terhubung dengan baik tanpa perbedaan nama variabel, komponen, maupun method.

## 2. Kesepakatan Model – Character

Class: `Character.java`

Field yang digunakan:

| No. | Field | Tipe Data |
|---|---|---|
| 1 | id | int |
| 2 | name | String |
| 3 | type | CharacterType |
| 4 | level | int |
| 5 | hitPoints | int |
| 6 | attackPower | int |
| 7 | mana | int |

Ketentuan:
- Model bertanggung jawab menyimpan data karakter.
- View tidak boleh mengubah aturan bisnis Model.
- Controller berkomunikasi dengan Model menggunakan method yang tersedia.

## 3. Kesepakatan View – FXML

File: `CharacterView.fxml`

Nama komponen `fx:id` yang disepakati:

| No. | fx:id | Komponen JavaFX | Fungsi |
|---|---|---|---|
| 1 | countLabel | Label | Menampilkan jumlah karakter |
| 2 | nameField | TextField | Mengisi nama karakter |
| 3 | typeCombo | ComboBox | Memilih tipe karakter |
| 4 | levelSpinner | Spinner | Mengisi level karakter |
| 5 | messageLabel | Label | Menampilkan pesan validasi |
| 6 | cardsBox | VBox | Menampilkan daftar kartu karakter |
| 7 | statusLabel | Label | Menampilkan status aplikasi |

## 4. Kesepakatan Controller

File: `CharacterController.java`

Method yang disepakati:

| No. | Nama Method | Fungsi |
|---|---|---|
| 1 | initialize() | Menginisialisasi komponen tampilan |
| 2 | handleSave() | Menangani proses penyimpanan karakter |
| 3 | refreshList() | Memperbarui daftar karakter |

Ketentuan:
- Nama method harus sama dengan yang dipanggil dari FXML.
- Tombol Simpan menggunakan `onAction="#handleSave"`.
- Controller bertugas menghubungkan View dengan Model.

## 5. Aturan Integrasi MVC

1. Model bertanggung jawab terhadap data dan aturan bisnis karakter.
2. View bertanggung jawab terhadap tampilan menggunakan JavaFX FXML.
3. Controller bertanggung jawab menghubungkan Model dan View.
4. Setiap anggota harus mengikuti nama field, fx:id, dan method yang telah disepakati.
5. Perubahan terhadap kontrak harus disetujui bersama anggota kelompok.

## 6. Pembagian Tugas Kelompok

| Peran | Tanggung Jawab |
|---|---|
| Model | Mengelola class Character, CharacterType, dan CharacterManager |
| View | Membuat tampilan CharacterView.fxml |
| Controller | Membuat CharacterController dan menghubungkan Model dengan View |

## 7. Persetujuan

Seluruh anggota kelompok menyetujui kesepakatan teknis ini sebagai pedoman pengembangan Character Manager FX v0.7.


Tanggal: ....................