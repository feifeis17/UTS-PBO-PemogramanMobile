# 🎓 Seminar Registration App

Aplikasi Android untuk pendaftaran seminar mahasiswa, dikembangkan sebagai tugas UTS mata kuliah **Pemrograman Mobile I**.

> **Nama**  : Feisal Ramdhani Riyadi
> **NIM**   : 24552011317
> **Kelas** : TIF RP 24D CNS
> **Dosen** : Erryck Norrys, S.Kom
> **Kampus**: Universitas Teknologi Bandung

---

## 📱 Tentang Aplikasi

Aplikasi ini merupakan pengembangan lanjutan dari project sebelumnya (Login & Register). Pada UTS ini ditambahkan fitur **Pendaftaran Seminar** sehingga alur aplikasi menjadi:

```
Login / Register → Halaman Utama → Form Pendaftaran → Hasil Pendaftaran
```

---

## ✨ Fitur Utama

### 1. Login & Register
- Halaman Login dengan validasi email dan password
- Halaman Register multi-step (nama, email, password, jenis kelamin, hobi)
- Kredensial login: `feisal@utb.ac.id` / `12345678` *(hardcode sesuai ketentuan soal)*

### 2. Halaman Utama (Home)
- Menampilkan judul aplikasi dan sambutan nama user
- Tombol **Daftar Seminar** untuk masuk ke form pendaftaran
- Tombol Logout dengan dialog konfirmasi

### 3. Form Pendaftaran Seminar
- Input **Nama Lengkap**
- Input **Email**
- Input **Nomor HP**
- Pilihan **Jenis Kelamin** (RadioButton: Laki-laki / Perempuan)
- Pilihan **Seminar** via Spinner (6 pilihan, hardcode)
- **Checkbox** persetujuan data

### 4. Validasi Real-time
- Semua field wajib diisi
- Email harus mengandung `@`
- Nomor HP: hanya angka, diawali `08`, panjang 10–13 digit
- Error langsung muncul saat mengetik *(real-time validation)*
- Checkbox wajib dicentang sebelum submit

### 5. Dialog Konfirmasi
- Muncul saat klik Submit: *"Apakah data yang Anda isi sudah benar?"*
- **Ya** → lanjut ke halaman hasil
- **Tidak** → tetap di halaman form

### 6. Halaman Hasil
- Menampilkan semua data yang telah diisi
- Pesan **"Pendaftaran Berhasil"**
- Tombol kembali ke halaman utama

---

## 🛠️ Teknologi yang Digunakan

| Komponen | Detail |
|---|---|
| Bahasa | Java |
| Min SDK | 26 (Android 8.0) |
| Target SDK | 36 |
| UI Framework | Material Design Components |
| Build Tool | Gradle 9.2.1 |
| IDE | Android Studio |

---

## 📁 Struktur Project

```
app/
├── java/com/feisal/tugas5/
│   ├── LoginActivity.java         # Halaman Login
│   ├── MainActivity.java          # Halaman Register
│   ├── HomeActivity.java          # Halaman Utama (setelah login)
│   ├── SeminarFormActivity.java   # Form Pendaftaran Seminar
│   └── SeminarResultActivity.java # Halaman Hasil Pendaftaran
│
└── res/
    ├── layout/
    │   ├── activity_login.xml
    │   ├── activity_main.xml
    │   ├── activity_home.xml
    │   ├── activity_seminar_form.xml
    │   └── activity_seminar_result.xml
    ├── drawable/                  # Icon & background assets
    ├── values/
    │   ├── colors.xml
    │   ├── strings.xml
    │   └── themes.xml
    └── anim/                      # Animasi transisi antar halaman
```

---

## 🚀 Cara Menjalankan

1. Clone repository ini
   ```bash
   git clone https://github.com/feifeis17/UTSPemogramanMobile.git
   ```
2. Buka dengan **Android Studio**
3. Tunggu Gradle selesai sync
4. Jalankan ke emulator atau HP fisik (min. Android 8.0)
5. Login menggunakan:
   - Email    : `feisal@utb.ac.id`
   - Password : `12345678`

---

## 🎥 Video Demo & Penjelasan

Link video penjelasan kode dan tampilan aplikasi:

> 📎 **[Klik di sini untuk menonton video](https://youtu.be/np11j1vcswo)**

Video mencakup:
- Penjelasan halaman Login
- Penjelasan halaman Utama
- Penjelasan Form Pendaftaran
- Demo validasi real-time
- Demo dialog konfirmasi
- Penjelasan halaman Hasil
- Penjelasan kode

---

## 📸 Screenshot

| Login | Home | Form | Hasil |
|---|---|---|---|
|*<img width="1080" height="2400" alt="Screenshot_20260426_205010_Tugas 5 Mobile Programming" src="https://github.com/user-attachments/assets/9bee2b91-9fbb-446a-b227-ee98a64d7e74" /><img width="1080" height="2400" alt="Screenshot_20260426_205104_Tugas 5 Mobile Programming" src="https://github.com/user-attachments/assets/7b24c152-b678-4436-a152-c20e6bd90b0a" />*|*<img width="1080" height="2400" alt="Screenshot_20260426_205129_Tugas 5 Mobile Programming" src="https://github.com/user-attachments/assets/7eacd460-9aa5-45aa-baf5-9ac22f36a8c6" />*|*<img width="1080" height="2400" alt="Screenshot_20260426_205210_Tugas 5 Mobile Programming" src="https://github.com/user-attachments/assets/0e55a15b-ed0b-43df-a980-07f7807c60b2" />* | *<img width="1080" height="2400" alt="Screenshot_20260426_205218_Tugas 5 Mobile Programming" src="https://github.com/user-attachments/assets/874dfb4e-8a1c-4fd6-a714-9d4075c3ca29" />* |

---

## 📝 Catatan

- Data seminar dibuat manual (hardcode) sesuai ketentuan soal
- Data login dibuat sederhana (hardcode) sesuai ketentuan soal
- Tampilan menggunakan Material Design dengan warna konsisten biru
