# 📁 Sistem Manajemen Proyek Kelompok
### UAS Pemrograman Berorientasi Objek (PBO) — Kelompok 6
**Program Studi Ilmu Komputer | Universitas Halu Oleo | 2026**

---

## 👥 Anggota Kelompok

| Nama | NIM | Tugas |
|---|---|---|
| Siti Surti | F1G124077 | Analisis kebutuhan & proposal |
| Alifah Lauthfiyah Nurwasilah | F1G124002 | Desain class diagram & diagram OOP |
| Jesita Aprimesti | F1G124032 | Implementasi class `Project` & `Member` |
| Sulfikar | F1G124052 | Implementasi class `Task` & `Notification` |
| Muhammad Zahran | F1G124070 | Implementasi class `ProjectManager` & integrasi |
| Muh Darul Ikram | F1G124067 | Testing, debugging & dokumentasi |

---

## 📖 Deskripsi Aplikasi

Aplikasi berbasis **Console (CLI)** untuk membantu mahasiswa atau tim mengelola proyek kelompok. Pengguna dapat membuat proyek, menambahkan anggota, menetapkan tugas, melacak kemajuan, dan mencetak laporan progres dalam format **PDF** secara otomatis.

### Fitur Utama
- ✅ Manajemen Proyek (Tambah, Lihat, Hapus Proyek)
- ✅ Manajemen Anggota (Registrasi, Login berdasarkan Peran)
- ✅ Manajemen Tugas (Assign tugas, Update status)
- ✅ Visual Progress Bar ASCII di konsol
- ✅ Notifikasi Pengingat Deadline (Email & SMS — Polimorfisme)
- ✅ Ekspor Laporan Progres ke **PDF** (JasperReports)

---

## 🛠️ Teknologi yang Digunakan

| Teknologi | Versi | Kegunaan |
|---|---|---|
| Java | 25 | Bahasa pemrograman utama |
| Maven | 3.x | Build tool & manajemen dependensi |
| MySQL | 8.0 | Database |
| Docker | - | Menjalankan kontainer MySQL |
| JDBC | - | Koneksi Java ke MySQL |
| JasperReports | 6.21.3 | Pembuatan laporan PDF |

---

## ⚠️ Prasyarat (Wajib Dipasang Sebelum Memulai)

Pastikan semua tools berikut sudah terpasang di komputer Anda sebelum memulai:

1. **Java Development Kit (JDK) versi 21+**
   Cek dengan perintah:
   ```bash
   java -version
   ```

2. **Apache Maven 3.x**
   Cek dengan perintah:
   ```bash
   mvn -version
   ```

3. **Docker & Docker Compose**
   Cek dengan perintah:
   ```bash
   docker --version
   docker compose version
   ```

---

## 🚀 Langkah-Langkah Menjalankan Aplikasi

### Langkah 1 — Clone / Unduh Repositori

Jika menggunakan Git:
```bash
git clone <URL_REPOSITORI>
cd uas_oop
```

Atau unduh sebagai ZIP dan ekstrak, lalu buka terminal di folder `uas_oop`.

---

### Langkah 2 — Jalankan Database MySQL dengan Docker

Aplikasi ini membutuhkan database MySQL yang berjalan. Kami menggunakan Docker agar tidak perlu instalasi MySQL secara manual.

```bash
docker compose up -d
```

> Perintah ini akan:
> - Mengunduh image MySQL 8.0 (hanya pertama kali, butuh koneksi internet)
> - Membuat kontainer bernama `project_management_mysql`
> - Membuat database `project_management_db` secara otomatis
> - Menjalankan file `schema.sql` (membuat tabel) dan `seed.sql` (mengisi data awal)
> - Database berjalan di port **3307**

**Verifikasi kontainer berjalan:**
```bash
docker compose ps
```
Pastikan status kolom `STATUS` tertulis `Up`.

**Data akun bawaan (dari seed.sql) yang bisa langsung digunakan login:**

| Username | Peran | Keterangan |
|---|---|---|
| `pm` | `PROJECT_MANAGER` | Akun Project Manager |
| `sulfikar` | `MEMBER` | Akun anggota |
| `jesita` | `MEMBER` | Akun anggota |
| `ikram` | `MEMBER` | Akun anggota |
| `zahran` | `MEMBER` | Akun anggota |

---

### Langkah 3 — Jalankan Aplikasi

Setelah database berjalan, jalankan aplikasi dengan Maven:

```bash
mvn compile exec:java
```

Jika koneksi database berhasil, Anda akan melihat tampilan menu utama:

```
Memulai aplikasi...
[INFO] Koneksi database sukses!

==============================================
   SISTEM MANAJEMEN PROYEK KELOMPOK (KEL 6)
==============================================
1. Login Pengguna
2. Registrasi Anggota Baru
3. Tampilkan Semua Anggota
4. Keluar
Pilih opsi (1-4):
```

---

### Langkah 4 — Cara Menggunakan Aplikasi

#### A. Login sebagai Project Manager
1. Pilih `1. Login Pengguna`
2. Masukkan username: **`pm`**
3. Anda akan masuk ke Menu Project Manager dengan opsi:
   - Tambah Proyek Baru
   - Tampilkan Semua Proyek
   - Kelola Proyek Spesifik (tambah anggota, berikan tugas, lihat progres, cetak PDF)

#### B. Login sebagai Anggota (Member)
1. Pilih `1. Login Pengguna`
2. Masukkan username: **`sulfikar`** (atau username anggota lain)
3. Anda akan masuk ke Menu Anggota dengan opsi:
   - Tampilkan Daftar Tugas Saya
   - Update Status Tugas (TODO → IN_PROGRESS → DONE)
   - Cek Notifikasi Pengingat Deadline

#### C. Mencetak Laporan PDF
1. Login sebagai **Project Manager**
2. Pilih `3. Kelola Proyek Spesifik`
3. Masukkan ID proyek (misal: `1`)
4. Pilih `5. Cetak Laporan Progres ke PDF`
5. File PDF akan tersimpan di folder **`reports/`** dengan nama `laporan_project_<ID>.pdf`

---

## 📦 Build Menjadi File JAR Tunggal (Distribusi)

Untuk menghasilkan satu file JAR mandiri yang sudah berisi seluruh dependensi (MySQL driver, JasperReports, dll.) sehingga bisa dijalankan tanpa Maven:

```bash
mvn clean package -DskipTests
```

Setelah selesai, akan terbentuk 2 file JAR di folder `target/`:
- `project-management-pbo-1.0-SNAPSHOT.jar` — JAR biasa (tanpa dependensi)
- `project-management-pbo-1.0-SNAPSHOT-jar-with-dependencies.jar` — **Fat JAR (gunakan ini)**

**Cara menjalankan Fat JAR:**
```bash
java -jar target/project-management-pbo-1.0-SNAPSHOT-jar-with-dependencies.jar
```

> ⚠️ **Penting:** Pastikan kontainer Docker MySQL tetap berjalan saat menjalankan JAR ini, karena aplikasi tetap membutuhkan koneksi ke database.

---

## 🗂️ Struktur Proyek

```
uas_oop/
├── database/
│   ├── schema.sql              # DDL: pembuatan tabel database
│   └── seed.sql                # DML: data awal (member & proyek)
├── docs/
│   └── proposal.md             # Proposal & analisis kebutuhan
├── reports/                    # Folder output laporan PDF (dibuat otomatis)
├── src/
│   ├── main/
│   │   ├── java/com/kelompok6/projectmanagement/
│   │   │   ├── Main.java                    # Entry point aplikasi
│   │   │   ├── config/
│   │   │   │   ├── AppConfig.java           # Pembaca application.properties
│   │   │   │   └── DatabaseConfig.java      # Konfigurasi koneksi JDBC
│   │   │   ├── model/                       # 5 Kelas Utama OOP
│   │   │   │   ├── INotifiable.java         # Interface notifikasi
│   │   │   │   ├── Member.java              # ⬅ Dikerjakan: Jesita
│   │   │   │   ├── Project.java             # ⬅ Dikerjakan: Jesita
│   │   │   │   ├── Task.java                # ⬅ Dikerjakan: Sulfikar
│   │   │   │   ├── Notification.java        # ⬅ Dikerjakan: Sulfikar (abstract)
│   │   │   │   ├── EmailNotification.java   # ⬅ Dikerjakan: Sulfikar (subclass)
│   │   │   │   ├── SMSNotification.java     # ⬅ Dikerjakan: Sulfikar (subclass)
│   │   │   │   └── ProjectManager.java      # ⬅ Dikerjakan: Zahran
│   │   │   ├── repository/                  # Akses database (JDBC)
│   │   │   │   ├── MemberRepository.java
│   │   │   │   ├── ProjectRepository.java
│   │   │   │   ├── TaskRepository.java
│   │   │   │   └── impl/
│   │   │   │       ├── MemberRepositoryImpl.java
│   │   │   │       ├── ProjectRepositoryImpl.java
│   │   │   │       └── TaskRepositoryImpl.java
│   │   │   ├── service/
│   │   │   │   └── ReportService.java       # Pembuatan laporan PDF
│   │   │   └── view/                        # Tampilan Menu CLI
│   │   │       ├── MainMenu.java
│   │   │       ├── ProjectManagerMenu.java
│   │   │       └── MemberMenu.java
│   │   └── resources/
│   │       ├── application.properties       # Konfigurasi database
│   │       └── reports/
│   │           └── laporan_project.jrxml    # Template desain laporan PDF
│   └── test/
│       └── java/com/kelompok6/projectmanagement/
│           └── RepositoryReportTest.java    # Kelas pengujian integrasi
├── compose.yaml                # Konfigurasi Docker MySQL
└── pom.xml                     # Konfigurasi Maven & dependensi
```

---

## ⚙️ Konfigurasi Database

Konfigurasi koneksi database ada di file:
**`src/main/resources/application.properties`**

```properties
db.url=jdbc:mysql://localhost:3307/project_management_db
db.username=root
db.password=root
app.name=Project UAS PBO
app.version=1.0.0
```

> Jika ingin mengganti port atau kredensial MySQL, sesuaikan juga di `compose.yaml`.

---

## 🧪 Menjalankan Pengujian Integrasi

Untuk memverifikasi bahwa koneksi database dan pembuatan PDF berfungsi dengan benar, jalankan kelas pengujian berikut:

```bash
mvn exec:exec \
  -Dexec.executable="java" \
  -Dexec.classpathScope="test" \
  -Dexec.args="-classpath %classpath com.kelompok6.projectmanagement.RepositoryReportTest"
```

Hasil yang diharapkan (semua OK):
```
================================================
    MEMULAI PENGUJIAN INTEGRASI DATABASE & PDF
================================================
[TEST] 1. Menguji penyimpanan Member...      -> [OK]
[TEST] 2. Menguji pencarian Member...        -> [OK]
[TEST] 3. Menguji pembuatan Project...       -> [OK]
[TEST] 4. Menguji penambahan Member...       -> [OK]
[TEST] 5. Menguji pembuatan Task...          -> [OK]
[TEST] 6. Menguji pembuatan laporan PDF...   -> [OK]
[TEST] 7. Membersihkan data uji...           -> [OK]
================================================
      PENGUJIAN SELESAI & SEMUA PENGUJIAN OK!
================================================
```

---

## 🧩 Konsep OOP yang Diterapkan

| Konsep OOP | Penerapan dalam Proyek |
|---|---|
| **Encapsulation** | Semua atribut di kelas model menggunakan `private`, diakses melalui getter/setter |
| **Inheritance** | `EmailNotification` dan `SMSNotification` mewarisi `Notification` |
| **Polymorphism** | Method `sendReminder()` dipanggil berbeda pada `EmailNotification` vs `SMSNotification` |
| **Abstraction** | `Notification` adalah `abstract class`; `INotifiable` adalah `interface` |

---

## ❓ Troubleshooting (Masalah Umum)

### ❌ Error: `Koneksi database gagal!`
**Penyebab:** Kontainer Docker MySQL belum berjalan.
**Solusi:**
```bash
docker compose up -d
docker compose ps   # Pastikan STATUS = Up
```

### ❌ Error: `No suitable driver found for jdbc:mysql://...`
**Penyebab:** Menjalankan file JAR biasa yang tidak berisi driver MySQL.
**Solusi:** Gunakan Fat JAR atau jalankan melalui Maven:
```bash
# Opsi 1: Gunakan Fat JAR
java -jar target/project-management-pbo-1.0-SNAPSHOT-jar-with-dependencies.jar

# Opsi 2: Gunakan Maven
mvn compile exec:java
```

### ❌ Error: `Port 3307 already in use`
**Penyebab:** Port 3307 sudah digunakan oleh aplikasi lain.
**Solusi:** Ganti port di `compose.yaml` (baris `"3307:3306"`) dan di `application.properties` (baris `db.url=...3307...`).

### ❌ Error: `Font not available to JVM`
**Penyebab:** Font yang digunakan di template `.jrxml` tidak tersedia di Linux JVM.
**Solusi:** Template sudah menggunakan font `SansSerif` yang universal. Jika error ini muncul, pastikan `laporan_project.jrxml` tidak diubah fontnya.

---

## 📝 Catatan Penting untuk Anggota Tim

> **Untuk Jesita, Sulfikar, dan Zahran:**
> Setelah Anda mengisi logika metode yang bertanda `// TODO` di kelas model masing-masing, lakukan hal berikut untuk memverifikasi tidak ada error:
> ```bash
> mvn compile
> ```
> Pastikan output-nya `BUILD SUCCESS` sebelum melakukan commit ke repositori bersama.
