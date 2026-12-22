# Character Manager FX v0.7 — Kelompok 3 (TP16-Kel3)

Migrasi Character Manager dari Swing (v0.6) ke JavaFX + FXML (v0.7), dilengkapi perluasan fitur Bagian B (`Reset`, perhitungan rata-rata level di Model, dan mini-challenge `URUT ATK` non-mutatif).  
Mata Kuliah Java Visual (SIH-6406) · UNPRI Prodi Sistem Informasi.

## Anggota dan Peran

| Nama | NIM | Peran | Username GitHub | Branch |
|------|-----|-------|-----------------|--------|
| Enjel Srimelda Damanik | 253303621267 | Model Manager | enjeldamanik92-blip | feature/model |
| Hendra Lampita Purba | 253303621272 | View Manager | hendrapurba636-create | feature/view |
| Nicolia Esrawati Siallagan | 253303621279 | Controller Manager | nicoliaesrawatis | feature/controller |

## Teknologi

Java 17+ · JavaFX 21 · Maven · Scene Builder · VS Code

## Cara Menjalankan

Prasyarat: **JDK 17+** dan **Maven** sudah terpasang di sistem.

```bash
git clone [https://github.com/enjeldamanik92-blip/character-manager-fx--tp16_kel3-.git](https://github.com/enjeldamanik92-blip/character-manager-fx--tp16_kel3-.git)
cd character-manager-fx--tp16_kel3-
mvn -q clean test-compile
mvn javafx:run

src/main/java/com/unpri/charactermanager/
  CharacterManagerApp.java
  CharacterController.java          (Controller Manager)
  model/
    Character.java                  (Model Manager)
    CharacterManager.java           (Model Manager)
    CharacterType.java              (Model Manager)
src/main/resources/com/unpri/charactermanager/view/
  CharacterView.fxml                (View Manager)
docs/
  01-kosong.png
  02-data.png
  03-error.png
  04-scene-builder.png
  05-model_bersih.png
  06-urut-atk.png

Alur MVC & Alasan Pembagian Lapisan
Simpan Karakter: View (klik SIMPAN KARAKTER) → CharacterController.handleSave() → CharacterManager.addCharacter() → CharacterController.refreshList() → View memperbarui daftar kartu, countLabel, dan avgLevelLabel.

Reset Form (Bagian B): View (klik RESET) → CharacterController.handleReset() membersihkan nameField, mengembalikan typeCombo dan levelSpinner ke nilai awal (1 + sinkronisasi editor teks "1"), serta menghapus pesan error tanpa mengubah data di Model.

Rata-rata Level (Bagian B): Dihitung di lapisan Model melalui CharacterManager.getAverageLevel() (mengembalikan 0.0 saat daftar kosong) dan ditampilkan oleh Controller pada avgLevelLabel.

Mini-Challenge — Urut ATK Tertinggi (Bagian B): View (klik URUT ATK) → CharacterController.handleSortByAtk() menyalin manager.getAllCharacters() ke ArrayList baru lalu mengurutkan salinan tersebut berdasarkan getAttackPower() menurun (Comparator.comparingInt(Character::getAttackPower).reversed()). Pengurutan dilakukan di Controller pada salinan daftar agar urutan penyimpanan asli di Model (CharacterManager) tetap terjaga dan tidak teracak.

## Screenshot
![Aplikasi kosong](docs/01-kosong.png)
![Aplikasi berisi data](docs/02-data.png)
![Pesan error validasi](docs/03-error.png)
![Scene Builder](docs/04-scene-builder.png)
![Hasil verifikasi terminal model/ bebas import GUI.](docs/05-model_bersih.png)
![Hasil klik URUT ATK](docs/06-urut-atk.png)

##Bukti Verifikasi Teknis
*Kemurnian Model (bebas import GUI):grep -rniE "javafx|javax\.swing|java\.awt" src/main/java/com/unpri/charactermanager/model/
Hasil: OK: model/ bebas import GUI
*Method Inti di Model & Controller:grep -rn "getAverageLevel\|findByType\|removeCharacter" src/main/java/com/unpri/charactermanager/model/
CharacterManager.java:58: public boolean removeCharacter(String name)
CharacterManager.java:74: public double getAverageLevel()
CharacterManager.java:85: public ArrayList<Character> findByType(CharacterType type)
*Binding FXML & Kompilasi Maven:mvn -q clean test-compile
grep -n "handleSortByAtk" src/main/java/com/unpri/charactermanager/CharacterController.java
107:    public void handleSortByAtk() {
grep -n "handleSortByAtk" src/main/resources/com/unpri/charactermanager/view/CharacterView.fxml
 73:                    onAction="#handleSortByAtk"

## Tabel Uji

| No | Input | Hasil Diharapkan | Hasil Nyata | Lapisan yang Menangkap |
| :-: | :--- | :--- | :--- | :--- |
| 1 | Nama kosong | Muncul pesan `"Nama wajib diisi"` | Isi setelah diuji | View / Controller |
| 2 | Nama kurang dari 3 karakter (`Al`) | Muncul pesan nama harus 3–20 karakter | Isi setelah diuji | View |
| 3 | Nama mengandung angka (`Arjuna99`) | Muncul pesan nama hanya boleh berisi huruf dan spasi | Isi setelah diuji | View |
| 4 | Nama duplikat (`arjuna`) | Muncul pesan nama sudah digunakan | Isi setelah diuji | Model |
| 5 | Nama memiliki spasi di awal/akhir (` Arjuna `) | Spasi dihapus dan duplikasi tetap diperiksa | Isi setelah diuji | View / Model |
| 6 | Level bukan angka (`abc`) | Muncul pesan level harus berupa angka | Isi setelah diuji | View / Controller |
| 7 | Level `0` | Muncul pesan level tidak valid | Isi setelah diuji | Model |
| 8 | Level `100` | Muncul pesan level tidak valid | Isi setelah diuji | Model |
| 9 | Nama `Gandalf`, tipe `MAGE`, level `10` | Karakter berhasil ditambahkan | Isi setelah diuji | Controller / Model |
| 10 | Klik `RESET` saat form terisi / ada pesan error | `nameField` kosong, tipe & level kembali ke awal (`1`), pesan error hilang, data tersimpan tetap aman | Isi setelah diuji | FXML / Controller |
| 11 | Rata-rata level saat daftar kosong vs terisi | Kosong tampil `0.0`; jika ada Lv `10` dan Lv `20` tampil `15.0` | Isi setelah diuji | Model (`getAverageLevel`) / Controller |
| 12 | Klik `URUT ATK` lalu tambah karakter baru | Kartu tampil urut ATK tertinggi (non-mutatif); saat karakter baru disimpan, urutan kembali mengikuti urutan asli di Model | Isi setelah diuji | FXML / Controller (salinan list) / Model |

**Catatan:** Kolom Hasil Nyata harus diisi setelah setiap pengujian benar-benar dilakukan pada aplikasi.

## Kolaborasi Git

- **Strategi Merge:** Merge commit (berdasarkan riwayat `git log --merges -n 15 --oneline` pada branch `main`).
- **Pull Request yang sudah merged:**

| PR | Commit | Branch Sumber | Status |
| :-: | :--- | :--- | :--- |
| `#10` | `4677ed3` | `feature/model` | Merged |
| `#9` | `b45be79` | `feature/view-update` | Merged |
| `#8` | `cd49cbb` | `feature/controller-extra` | Merged |
| `#7` | `649dc96` | `feature/model` | Merged |
| `#6` | `1355296` | `fix/controller-match-fxml` | Merged |
| `#1` | `a603b19` | `feature/controller` | Merged |


## Pembagian Kerja (jika kelompok 2 orang, tulis perangkapan peran)
## Pembagian Kerja

Proyek Character Manager FX v0.7 dikerjakan oleh tiga anggota kelompok dengan pembagian tugas sebagai berikut:

1. **Model Manager:** Bertanggung jawab membuat dan mengelola kelas Character, CharacterType, dan CharacterManager. Selain itu, melakukan pengujian Model melalui ModelCheck.java serta membuat dokumentasi bagian Model.01

2. **View Manager:** Bertanggung jawab merancang dan membuat tampilan aplikasi menggunakan JavaFX FXML dan Scene Builder sesuai rancangan yang ditentukan.

3. **Controller Manager:** Bertanggung jawab membuat CharacterController.java, CharacterManagerApp.java, serta mengatur konfigurasi Maven dan menghubungkan Model dengan View.

Seluruh anggota bekerja menggunakan branch masing-masing dan melakukan penggabungan kode melalui Pull Request di GitHub.

## Analisis Individu (Google Docs, Bagian E di AP22)
- [Nama 1]: [[link](https://docs.google.com/document/d/1LWAJTKbzooAY9rs9QK19l3Az3TvDsVRINjYNbnrljx0/edit?usp=sharing)]
- [Nama 2]: [[(https://docs.google.com/document/d/1dU_yorVP3DAH690E-cAogu3PRiI7y39fBUuBI24a7z4/edit?usp=sharing)]
- [Nama 3]: [[link](https://docs.google.com/document/d/18zxFiKu7D2ECsJB6GLDEcReL54DI_tpXUWa9h7AN3VA/edit?usp=sharing)]