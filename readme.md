# Character Manager FX v0.7 — Kelompok [Kode Kelompok]

Migrasi Character Manager dari Swing (v0.6) ke JavaFX + FXML (v0.7).
Mata Kuliah Java Visual (SIH-6406) · UNPRI Prodi Sistem Informasi.

## Anggota dan Peran
| Nama | NIM | Peran | Username GitHub | Branch |
|------|-----|-------|-----------------|--------|
| [Enjel Srimelda Damanik] | [253303621267] | Model Manager      | [enjeldamanik92@gmail.com] | feature/model |
| [Hendra Lampita Purba] | [253303621272] | View Manager       | [hendrapurba636@gmail.com] | feature/view |
| [Nicolia Esrawati Siallgan] | [253303621279] | Controller Manager | [nicoliaesrawatis@gmail.com] | feature/controller |

## Teknologi
Java 17 · JavaFX 21 · Maven · Scene Builder · VS Code

## Cara Menjalankan
    git clone [git clone https://github.com/enjeldamanik92@gmail.com/character-manager-fx--tp16_kel3-.git]
    cd [character-manager-fx--tp16_kel3-]
    mvn javafx:run

## Struktur Project
    src/main/java/com/unpri/charactermanager/
      CharacterManagerApp.java
      model/       (Model Manager)
      view/        (CharacterController — Controller Manager)
    src/main/resources/com/unpri/charactermanager/view/
      CharacterView.fxml   (View Manager)

## Alur MVC (tombol Simpan)
View (klik Simpan) -> Controller.handleSave() -> Model.addCharacter()
-> Controller.refreshList() -> View (kartu dan bar status diperbarui)

## Screenshot
![Aplikasi kosong](docs/01-kosong.jpeg)
![Aplikasi berisi data](docs/02-data.jpeg)
![Pesan error validasi](docs/03-error.jpeg)
![Scene Builder](docs/04-scene-builder.jpeg)

## Bukti Model Bersih
Perintah: grep -rn "javafx\|javax.swing" src/main/java/com/unpri/charactermanager/model
Hasil: 
![model bersih](docs/05-model_bersih.png)

## Tabel Uji

| No | Input | Hasil Diharapkan | Hasil Nyata | Lapisan yang Menangkap |
|---|---|---|---|---|
| 1 | Nama kosong | Muncul pesan "Nama wajib diisi" | Isi setelah diuji | View / Controller |
| 2 | Nama kurang dari 3 karakter (Al) | Muncul pesan nama harus 3–20 karakter | Isi setelah diuji | View |
| 3 | Nama mengandung angka (Arjuna99) | Muncul pesan nama hanya boleh berisi huruf dan spasi | Isi setelah diuji | View |
| 4 | Nama duplikat (arjuna) | Muncul pesan nama sudah digunakan | Isi setelah diuji | Model |
| 5 | Nama memiliki spasi di awal/akhir ( Arjuna ) | Spasi dihapus dan duplikasi tetap diperiksa | Isi setelah diuji | View / Model |
| 6 | Level bukan angka (abc) | Muncul pesan level harus berupa angka | Isi setelah diuji | View / Controller |
| 7 | Level 0 | Muncul pesan level tidak valid | Isi setelah diuji | Model |
| 8 | Level 100 | Muncul pesan level tidak valid | Isi setelah diuji | Model |
| 9 | Nama Gandalf, tipe MAGE, level 10 | Karakter berhasil ditambahkan | Isi setelah diuji | Controller / Model |
| 10 | Data karakter valid lainnya | Karakter berhasil ditambahkan dan ditampilkan | Isi setelah diuji | Controller / Model |

**Catatan:** Kolom Hasil Nyata harus diisi setelah setiap pengujian benar-benar dilakukan pada aplikasi.

## Kolaborasi Git
- Merge strategy: [Squash and merge / Merge commit]
- Pull Request yang sudah merged:
  - [PR #1 judul](Feature/model)
  - [PR #2 judul](Feature/view update- #9
)
  - [PR #3 judul](Feature/controller- #1
)

## Pembagian Kerja (jika kelompok 2 orang, tulis perangkapan peran)
## Pembagian Kerja

Proyek Character Manager FX v0.7 dikerjakan oleh tiga anggota kelompok dengan pembagian tugas sebagai berikut:

1. **Model Manager:** Bertanggung jawab membuat dan mengelola kelas Character, CharacterType, dan CharacterManager. Selain itu, melakukan pengujian Model melalui ModelCheck.java serta membuat dokumentasi bagian Model.

2. **View Manager:** Bertanggung jawab merancang dan membuat tampilan aplikasi menggunakan JavaFX FXML dan Scene Builder sesuai rancangan yang ditentukan.

3. **Controller Manager:** Bertanggung jawab membuat CharacterController.java, CharacterManagerApp.java, serta mengatur konfigurasi Maven dan menghubungkan Model dengan View.

Seluruh anggota bekerja menggunakan branch masing-masing dan melakukan penggabungan kode melalui Pull Request di GitHub.

## Analisis Individu (Google Docs, Bagian E di AP22)
- [Nama 1]: [[link](https://docs.google.com/document/d/1LWAJTKbzooAY9rs9QK19l3Az3TvDsVRINjYNbnrljx0/edit?usp=sharing)]
- [Nama 2]: [[(https://docs.google.com/document/d/1dU_yorVP3DAH690E-cAogu3PRiI7y39fBUuBI24a7z4/edit?usp=sharing)]
- [Nama 3]: [[link](https://docs.google.com/document/d/18zxFiKu7D2ECsJB6GLDEcReL54DI_tpXUWa9h7AN3VA/edit?usp=sharing)]