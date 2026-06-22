# 📊 Alur Aplikasi (Application Flow)
## Sistem Manajemen Proyek Kelompok — Kelompok 6

Dokumen ini menjelaskan alur lengkap semua kasus aksi yang dapat dilakukan pengguna di dalam aplikasi.

---

## 🗺️ Gambaran Umum Alur Aplikasi

```
[START]
   │
   ▼
[Aplikasi Dimulai] ──── Cek Koneksi Database ────► [GAGAL] → Tampilkan Error & Keluar
   │
   ▼ (Koneksi Berhasil)
[MENU UTAMA]
   ├──► 1. Login Pengguna
   ├──► 2. Registrasi Anggota Baru
   ├──► 3. Tampilkan Semua Anggota
   └──► 4. Keluar → [END]
```

---

## 🔄 Flow 1 — Startup & Koneksi Database

**Aktor:** Sistem  
**Trigger:** Aplikasi dijalankan (`mvn compile exec:java`)

```
[Mulai]
   │
   ▼
Sistem membaca file application.properties
   │
   ├── db.url      = jdbc:mysql://localhost:3307/project_management_db
   ├── db.username = root
   └── db.password = root
   │
   ▼
Sistem mencoba koneksi ke MySQL melalui JDBC
   │
   ├──► [GAGAL] ──────────────────────────────────────────────────────────────►
   │         Tampilkan pesan:                                                   │
   │         "[WARNING] Koneksi database gagal!"                                │
   │         "Error: <detail error>"                                             │
   │         "Pastikan container mysql berjalan di port 3307."                  │
   │         Program berhenti (return)                                           │
   │                                                                            ▼
   │                                                                          [END]
   │
   └──► [BERHASIL]
         Tampilkan: "[INFO] Koneksi database sukses!"
         │
         ▼
      Jalankan MainMenu.show()
         │
         ▼
      [MENU UTAMA]
```

---

## 🔄 Flow 2 — Menu Utama

**Aktor:** Semua Pengguna  
**Kondisi:** Aplikasi sudah terhubung ke database

```
[MENU UTAMA]
│
├── Tampilkan:
│   "=== SISTEM MANAJEMEN PROYEK KELOMPOK (KEL 6) ==="
│   "1. Login Pengguna"
│   "2. Registrasi Anggota Baru"
│   "3. Tampilkan Semua Anggota"
│   "4. Keluar"
│
└── Input Pengguna:
    ├──► "1" → [Flow 3: Login Pengguna]
    ├──► "2" → [Flow 4: Registrasi Anggota]
    ├──► "3" → [Flow 5: Tampilkan Semua Anggota]
    ├──► "4" → Tampilkan "Terima kasih..." → [END]
    └──► (input lain) → Tampilkan "[ERROR] Opsi tidak valid." → Kembali ke Menu Utama
```

---

## 🔄 Flow 3 — Login Pengguna

**Aktor:** Semua Pengguna  
**Kondisi:** Dari Menu Utama, pilih opsi 1

```
[Login Pengguna]
│
├── Tampilkan header "─── LOGIN ───"
│
├── Input: "Masukkan Username:"
│
├── Validasi Input:
│   ├──► (username kosong) → "[ERROR] Username tidak boleh kosong." → Kembali ke Menu Utama
│   └──► (username diisi) → Lanjut
│
├── Query ke database: SELECT * FROM members WHERE username = ?
│
├── Hasil Query:
│   ├──► [Tidak Ditemukan]
│   │     Tampilkan: "[ERROR] Anggota dengan username '...' tidak ditemukan."
│   │     Kembali ke Menu Utama
│   │
│   └──► [Ditemukan]
│         Tampilkan: "[SUCCESS] Login berhasil! Selamat datang, <Nama> (<Role>)"
│         │
│         ├──► Role = "PROJECT_MANAGER"
│         │     Jalankan ProjectManagerMenu.show()
│         │     → [Flow 6: Menu Project Manager]
│         │
│         └──► Role = "MEMBER"
│               Jalankan MemberMenu.show()
│               → [Flow 10: Menu Anggota]
```

---

## 🔄 Flow 4 — Registrasi Anggota Baru

**Aktor:** Semua Pengguna  
**Kondisi:** Dari Menu Utama, pilih opsi 2

```
[Registrasi Anggota Baru]
│
├── Tampilkan header "─── REGISTRASI ───"
│
├── Input: "Masukkan Nama Lengkap:"
├── Input: "Masukkan Username:"
│
├── Validasi Input:
│   └──► (nama atau username kosong)
│         "[ERROR] Nama dan Username tidak boleh kosong."
│         Kembali ke Menu Utama
│
├── Cek keunikan username di database: SELECT * FROM members WHERE username = ?
│   ├──► [Sudah Ada]
│   │     "[ERROR] Username '...' sudah digunakan."
│   │     Kembali ke Menu Utama
│   │
│   └──► [Belum Ada] → Lanjut
│
├── Tampilkan:
│   "Pilih Peran:"
│   "1. PROJECT_MANAGER"
│   "2. MEMBER"
│
├── Input Peran:
│   ├──► "1" → role = "PROJECT_MANAGER"
│   ├──► "2" → role = "MEMBER"
│   └──► (lain) → "[ERROR] Pilihan tidak valid. Registrasi dibatalkan."
│                   Kembali ke Menu Utama
│
├── INSERT INTO members (name, username, role) VALUES (?, ?, ?)
│
└──► [BERHASIL]
      "[SUCCESS] Anggota berhasil didaftarkan dengan ID: <ID>"
      Kembali ke Menu Utama
```

---

## 🔄 Flow 5 — Tampilkan Semua Anggota

**Aktor:** Semua Pengguna  
**Kondisi:** Dari Menu Utama, pilih opsi 3

```
[Tampilkan Semua Anggota]
│
├── Query: SELECT * FROM members
│
├── Hasil:
│   ├──► [Kosong] → "Belum ada anggota yang terdaftar." → Kembali ke Menu Utama
│   │
│   └──► [Ada Data]
│         Tampilkan tabel:
│         ┌──────┬──────────────────────┬─────────────────┬─────────────────┐
│         │ ID   │ Nama                 │ Username        │ Role            │
│         ├──────┼──────────────────────┼─────────────────┼─────────────────┤
│         │ 1    │ Project Manager      │ pm              │ PROJECT_MANAGER │
│         │ 2    │ Sulfikar             │ sulfikar        │ MEMBER          │
│         │ ...  │ ...                  │ ...             │ ...             │
│         └──────┴──────────────────────┴─────────────────┴─────────────────┘
│
└── Kembali ke Menu Utama
```

---

## 🔄 Flow 6 — Menu Project Manager

**Aktor:** Pengguna dengan Role `PROJECT_MANAGER`  
**Kondisi:** Setelah login berhasil sebagai Project Manager

```
[MENU PROJECT MANAGER]
│
├── Tampilkan:
│   "=== MENU PROJECT MANAGER ==="
│   "1. Tambah Proyek Baru"
│   "2. Tampilkan Semua Proyek"
│   "3. Kelola Proyek Spesifik"
│   "4. Kembali ke Menu Utama"
│
└── Input Pengguna:
    ├──► "1" → [Flow 7: Tambah Proyek Baru]
    ├──► "2" → [Flow 8: Tampilkan Semua Proyek]
    ├──► "3" → [Flow 9: Kelola Proyek Spesifik]
    ├──► "4" → Kembali ke Menu Utama
    └──► (lain) → "[ERROR] Opsi tidak valid." → Kembali ke Menu PM
```

---

## 🔄 Flow 7 — Tambah Proyek Baru

**Aktor:** Project Manager  
**Kondisi:** Dari Menu PM, pilih opsi 1

```
[Tambah Proyek Baru]
│
├── Tampilkan header "─── TAMBAH PROYEK ───"
│
├── Input: "Masukkan Nama Proyek:"
├── Input: "Masukkan Deskripsi Proyek:"
│
├── Validasi:
│   └──► (nama kosong) → "[ERROR] Nama proyek tidak boleh kosong." → Kembali ke Menu PM
│
├── INSERT INTO projects (name, description) VALUES (?, ?)
│   └── Dapatkan ID proyek yang baru dibuat
│
├── INSERT INTO project_members (project_id, member_id, project_role)
│   └── Otomatis tambahkan PM yang sedang login sebagai anggota dengan peran "Project Manager"
│
└──► "[SUCCESS] Proyek '<nama>' berhasil dibuat dengan ID: <ID>"
      Kembali ke Menu PM
```

---

## 🔄 Flow 8 — Tampilkan Semua Proyek

**Aktor:** Project Manager  
**Kondisi:** Dari Menu PM, pilih opsi 2

```
[Tampilkan Semua Proyek]
│
├── Query: SELECT * FROM projects
│
├── Hasil:
│   ├──► [Kosong] → "Belum ada proyek yang terdaftar." → Kembali ke Menu PM
│   │
│   └──► [Ada Data]
│         Tampilkan tabel:
│         ┌──────┬──────────────────────────┬───────────────────────────────────┐
│         │ ID   │ Nama Proyek              │ Deskripsi                         │
│         ├──────┼──────────────────────────┼───────────────────────────────────┤
│         │ 1    │ Website UMKM Desa        │ Aplikasi website untuk profil...  │
│         └──────┴──────────────────────────┴───────────────────────────────────┘
│
└── Kembali ke Menu PM
```

---

## 🔄 Flow 9 — Kelola Proyek Spesifik

**Aktor:** Project Manager  
**Kondisi:** Dari Menu PM, pilih opsi 3

```
[Kelola Proyek Spesifik]
│
├── Input: "Masukkan ID Proyek yang ingin dikelola:"
│
├── Validasi:
│   ├──► (bukan angka) → "[ERROR] ID harus berupa angka." → Kembali ke Menu PM
│   └──► (angka valid) → Query: SELECT * FROM projects WHERE id = ?
│
├── Hasil Query:
│   ├──► [Tidak Ditemukan] → "[ERROR] Proyek dengan ID <X> tidak ditemukan." → Kembali ke Menu PM
│   │
│   └──► [Ditemukan] → Masuk ke Sub-Menu Kelola Proyek
│
[SUB-MENU KELOLA PROYEK: <Nama Proyek>]
│
├── Tampilkan:
│   "1. Tampilkan Detail Proyek & Anggota"
│   "2. Tambahkan Anggota ke Proyek"
│   "3. Berikan Tugas ke Anggota"
│   "4. Tampilkan Laporan Progres Visual"
│   "5. Cetak Laporan Progres ke PDF (JasperReports)"
│   "6. Hapus Proyek"
│   "7. Kembali"
│
└── Input Pengguna:
    ├──► "1" → [Flow 9A: Detail Proyek]
    ├──► "2" → [Flow 9B: Tambah Anggota ke Proyek]
    ├──► "3" → [Flow 9C: Berikan Tugas ke Anggota]
    ├──► "4" → [Flow 9D: Visual Progress Bar]
    ├──► "5" → [Flow 9E: Cetak Laporan PDF]
    ├──► "6" → [Flow 9F: Hapus Proyek]
    ├──► "7" → Kembali ke Menu PM
    └──► (lain) → "[ERROR] Opsi tidak valid." → Kembali ke Sub-Menu
```

### Flow 9A — Tampilkan Detail Proyek & Anggota

```
[Detail Proyek]
│
├── Tampilkan informasi proyek:
│   "ID        : <id>"
│   "Nama      : <nama>"
│   "Deskripsi : <deskripsi>"
│
├── Query anggota: SELECT * FROM members JOIN project_members WHERE project_id = ?
│   ├──► [Kosong] → "- Belum ada anggota."
│   └──► [Ada] → Tampilkan daftar anggota:
│                 "• <Nama> (@<username>) - Peran: <project_role>"
│
├── Query tugas: SELECT * FROM tasks WHERE project_id = ? ORDER BY deadline ASC
│   ├──► [Kosong] → "- Belum ada tugas."
│   └──► [Ada] → Tampilkan tabel:
│         ┌──────┬──────────────────────┬─────────────────┬────────────┬────────────┐
│         │ ID   │ Judul                │ Penerima        │ Deadline   │ Status     │
│         ├──────┼──────────────────────┼─────────────────┼────────────┼────────────┤
│         │ 1    │ Membuat database...  │ Sulfikar        │ 2026-06-25 │ TODO       │
│         └──────┴──────────────────────┴─────────────────┴────────────┴────────────┘
│
└── Kembali ke Sub-Menu Kelola Proyek
```

### Flow 9B — Tambahkan Anggota ke Proyek

```
[Tambah Anggota ke Proyek]
│
├── Input: "Masukkan Username Anggota yang ingin ditambahkan:"
│
├── Query: SELECT * FROM members WHERE username = ?
│   ├──► [Tidak Ditemukan]
│   │     "[ERROR] Anggota dengan username '...' tidak ditemukan di sistem."
│   │     Kembali ke Sub-Menu
│   │
│   └──► [Ditemukan] → Cek apakah sudah anggota proyek ini
│
├── Cek duplikasi:
│   ├──► [Sudah Anggota]
│   │     "[ERROR] Anggota tersebut sudah tergabung dalam proyek."
│   │     Kembali ke Sub-Menu
│   │
│   └──► [Belum Anggota] → Lanjut
│
├── Input: "Masukkan Peran Anggota di Proyek ini (misal: UI Designer):"
│   └──► (kosong) → default ke "Developer"
│
├── INSERT INTO project_members (project_id, member_id, project_role)
│
└──► "[SUCCESS] <Nama> berhasil ditambahkan ke proyek sebagai <Peran>"
      Kembali ke Sub-Menu
```

### Flow 9C — Berikan Tugas ke Anggota

```
[Berikan Tugas ke Anggota]
│
├── Cek daftar anggota proyek:
│   └──► [Kosong]
│         "[ERROR] Tidak dapat memberikan tugas karena belum ada anggota di proyek."
│         Kembali ke Sub-Menu
│
├── Tampilkan daftar anggota proyek dengan nomor:
│   "1. Sulfikar (Backend Developer)"
│   "2. Jesita (Frontend Developer)"
│   ...
│
├── Input: "Pilih nomor anggota penerima tugas:"
│   ├──► (bukan angka) → "[ERROR] Input harus berupa angka." → Kembali ke Sub-Menu
│   ├──► (di luar jangkauan) → "[ERROR] Pilihan di luar jangkauan." → Kembali ke Sub-Menu
│   └──► (valid) → Simpan member yang dipilih → Lanjut
│
├── Input: "Masukkan Judul Tugas:"
├── Input: "Masukkan Deskripsi Tugas:"
├── Input: "Masukkan Tenggat Waktu (YYYY-MM-DD):"
│
├── Validasi:
│   ├──► (judul kosong) → "[ERROR] Judul dan Tenggat Waktu tidak boleh kosong." → Kembali
│   └──► (format tanggal salah) → "[ERROR] Format tanggal salah. Gunakan YYYY-MM-DD." → Kembali
│
├── INSERT INTO tasks (project_id, assigned_member_id, title, description, deadline, status)
│   └── status default = "TODO"
│
└──► "[SUCCESS] Tugas '<judul>' berhasil ditugaskan kepada <Nama Anggota>"
      Kembali ke Sub-Menu
```

### Flow 9D — Tampilkan Laporan Progres Visual (Progress Bar ASCII)

```
[Visual Progress Bar]
│
├── Query: SELECT * FROM tasks WHERE project_id = ?
│   └──► [Kosong] → "Belum ada tugas di proyek ini." → Kembali ke Sub-Menu
│
├── Hitung statistik:
│   ├── Total tugas = jumlah semua tugas
│   ├── todo      = jumlah tugas dengan status "TODO"
│   ├── inProgress = jumlah tugas dengan status "IN_PROGRESS"
│   └── done      = jumlah tugas dengan status "DONE"
│
├── Hitung persentase selesai:
│   percentDone = (done / total) × 100
│
├── Render progress bar ASCII (panjang 20 karakter):
│   filledLength = round((percentDone / 100) × 20)
│   "█" untuk bagian terisi, "░" untuk bagian kosong
│
└── Tampilkan:
    "Proyek   : Website UMKM Desa"
    "Progres  : [████████████░░░░░░░░] 60.00%"
    "Rincian  :"
    "  • TODO        : 1 tugas"
    "  • IN PROGRESS : 1 tugas"
    "  • DONE        : 3 tugas"
    "  • Total       : 5 tugas"
    └── Kembali ke Sub-Menu
```

### Flow 9E — Cetak Laporan Progres ke PDF

```
[Cetak Laporan PDF — JasperReports]
│
├── Tampilkan: "Sedang membuat laporan PDF progres proyek..."
│
├── Load template dari classpath: "reports/laporan_project.jrxml"
│   └──► [Tidak Ditemukan] → "Template tidak ditemukan!" → Kembali ke Sub-Menu
│
├── JasperCompileManager.compileReport(inputStream)
│   └── Kompilasi XML JRXML menjadi objek JasperReport
│
├── Set parameter laporan:
│   ├── projectId   = <id proyek>
│   ├── projectName = <nama proyek>
│   └── projectDesc = <deskripsi proyek>
│
├── JasperFillManager.fillReport(jasperReport, parameters, connection)
│   └── Query otomatis ke database:
│       SELECT t.id, t.title, t.description, t.deadline, t.status, m.name
│       FROM tasks t JOIN members m ON t.assigned_member_id = m.id
│       WHERE t.project_id = <projectId>
│       ORDER BY t.deadline ASC
│
├── Buat folder "reports/" jika belum ada
│
├── JasperExportManager.exportReportToPdfFile(jasperPrint, outputPath)
│   └── outputPath = "reports/laporan_project_<ID>.pdf"
│
├── Hasil:
│   ├──► [BERHASIL]
│   │     "[SUCCESS] Laporan PDF berhasil dibuat!"
│   │     "Lokasi File: reports/laporan_project_<ID>.pdf"
│   │
│   └──► [GAGAL]
│         "Gagal menghasilkan laporan PDF!"
│         Tampilkan detail error
│
└── Kembali ke Sub-Menu Kelola Proyek
```

### Flow 9F — Hapus Proyek

```
[Hapus Proyek]
│
├── Tampilkan konfirmasi:
│   "Apakah Anda yakin ingin menghapus proyek '<nama>'? (y/N):"
│
├── Input Konfirmasi:
│   ├──► "y" atau "Y"
│   │     DELETE FROM projects WHERE id = ?
│   │     (Cascade: project_members & tasks juga ikut terhapus otomatis)
│   │     "[SUCCESS] Proyek berhasil dihapus."
│   │     Kembali ke Menu PM
│   │
│   └──► (input lain)
│         "Penghapusan dibatalkan."
│         Kembali ke Sub-Menu Kelola Proyek
```

---

## 🔄 Flow 10 — Menu Anggota (Member)

**Aktor:** Pengguna dengan Role `MEMBER`  
**Kondisi:** Setelah login berhasil sebagai Member

```
[MENU ANGGOTA]
│
├── Tampilkan:
│   "=== MENU ANGGOTA ==="
│   "1. Tampilkan Daftar Tugas Saya"
│   "2. Update Status Tugas"
│   "3. Cek Notifikasi Pengingat Tenggat Waktu"
│   "4. Kembali ke Menu Utama"
│
└── Input Pengguna:
    ├──► "1" → [Flow 11: Tampilkan Tugas Saya]
    ├──► "2" → [Flow 12: Update Status Tugas]
    ├──► "3" → [Flow 13: Notifikasi Deadline]
    ├──► "4" → Kembali ke Menu Utama
    └──► (lain) → "[ERROR] Opsi tidak valid." → Kembali ke Menu Anggota
```

---

## 🔄 Flow 11 — Tampilkan Daftar Tugas Saya

**Aktor:** Member  
**Kondisi:** Dari Menu Anggota, pilih opsi 1

```
[Tampilkan Daftar Tugas Saya]
│
├── Query: SELECT * FROM tasks WHERE assigned_member_id = ? ORDER BY deadline ASC
│   (? = ID member yang sedang login)
│
├── Hasil:
│   ├──► [Kosong]
│   │     "Anda belum ditugaskan tugas apa pun."
│   │     Kembali ke Menu Anggota
│   │
│   └──► [Ada Data]
│         Untuk setiap tugas, ambil nama proyek:
│         SELECT * FROM projects WHERE id = <project_id>
│         │
│         Tampilkan tabel:
│         ┌──────┬──────────────────────┬──────────────────────┬────────────┬────────────┐
│         │ ID   │ Proyek               │ Judul Tugas          │ Deadline   │ Status     │
│         ├──────┼──────────────────────┼──────────────────────┼────────────┼────────────┤
│         │ 1    │ Website UMKM Desa    │ Membuat database...  │ 2026-06-25 │ TODO       │
│         └──────┴──────────────────────┴──────────────────────┴────────────┴────────────┘
│
└── Kembali ke Menu Anggota
```

---

## 🔄 Flow 12 — Update Status Tugas

**Aktor:** Member  
**Kondisi:** Dari Menu Anggota, pilih opsi 2

```
[Update Status Tugas]
│
├── Query semua tugas milik member yang login:
│   SELECT * FROM tasks WHERE assigned_member_id = ?
│   └──► [Kosong]
│         "[ERROR] Anda tidak memiliki tugas untuk diupdate."
│         Kembali ke Menu Anggota
│
├── Input: "Masukkan ID Tugas yang ingin diupdate:"
│   └──► (bukan angka) → "[ERROR] ID harus berupa angka." → Kembali ke Menu Anggota
│
├── Verifikasi kepemilikan:
│   Loop daftar tugas milik member → cari task dengan ID yang diinput
│   ├──► [Tidak Ditemukan / Milik Orang Lain]
│   │     "[ERROR] Tugas dengan ID <X> tidak ditemukan atau bukan milik Anda."
│   │     Kembali ke Menu Anggota
│   │
│   └──► [Ditemukan & Milik Sendiri] → Lanjut
│
├── Tampilkan pilihan status:
│   "1. TODO"
│   "2. IN_PROGRESS"
│   "3. DONE"
│
├── Input Pilihan:
│   ├──► "1" → newStatus = "TODO"
│   ├──► "2" → newStatus = "IN_PROGRESS"
│   ├──► "3" → newStatus = "DONE"
│   └──► (lain) → "[ERROR] Pilihan tidak valid. Update dibatalkan." → Kembali ke Menu Anggota
│
├── UPDATE tasks SET status = ? WHERE id = ?
│   (Simpan ke database melalui TaskRepository)
│
├── task.updateStatus(newStatus)
│   (Update atribut objek di memori — Konsep OOP: memanggil method model)
│
└──► "[SUCCESS] Status tugas berhasil diubah menjadi <status>"
      Kembali ke Menu Anggota
```

---

## 🔄 Flow 13 — Cek Notifikasi Pengingat Tenggat Waktu

**Aktor:** Member  
**Kondisi:** Dari Menu Anggota, pilih opsi 3  
**Konsep OOP:** Polymorphism — `EmailNotification` & `SMSNotification` mewarisi `Notification`

```
[Cek Notifikasi Deadline]
│
├── Query semua tugas milik member yang login:
│   SELECT * FROM tasks WHERE assigned_member_id = ?
│   └──► [Kosong] → "Anda tidak memiliki tugas apa pun." → Kembali ke Menu Anggota
│
├── Ambil tanggal hari ini: LocalDate.now()
│
├── Loop setiap tugas:
│   │
│   ├── Skip jika status = "DONE" (tugas yang selesai tidak perlu diingatkan)
│   │
│   ├── Hitung selisih hari: daysRemaining = deadline - today
│   │
│   └── Cek apakah daysRemaining <= 3 (mendekati atau melebihi deadline)
│       │
│       ├──► [TIDAK] → Lewati tugas ini, cek tugas berikutnya
│       │
│       └──► [YA] → Buat pesan notifikasi:
│                   msg = "Tugas '<judul>' akan tenggat dalam <X> hari lagi (<tanggal>)."
│                   │
│                   ├── Buat objek: Notification email = new EmailNotification(msg, task)
│                   │   (Polymorphism: variabel bertipe Notification, isi EmailNotification)
│                   ├── Buat objek: Notification sms = new SMSNotification(msg, task)
│                   │   (Polymorphism: variabel bertipe Notification, isi SMSNotification)
│                   │
│                   ├── Panggil: email.sendReminder()
│                   │   Output:
│                   │   "📬 [NOTIFIKASI EMAIL]"
│                   │   "Kepada ID Member   : <id>"
│                   │   "Subjek             : PENGINGAT: <JUDUL TUGAS>"
│                   │   "Isi Pesan          : <msg>"
│                   │
│                   └── Panggil: sms.sendReminder()
│                       Output:
│                       "💬 [NOTIFIKASI SMS]"
│                       "Penerima ID Member : <id>"
│                       "Isi SMS            : <msg>"
│
├── Setelah semua tugas diperiksa:
│   ├──► (alertCount = 0)
│   │     "Bagus! Tidak ada tugas aktif yang mendekati tenggat waktu (<= 3 hari)."
│   │
│   └──► (alertCount > 0)
│         "[INFO] Total <N> pengingat tenggat waktu telah diproses."
│
└── Kembali ke Menu Anggota
```

---

## 🔄 Flow 14 — Keluar Aplikasi

**Aktor:** Semua Pengguna  
**Kondisi:** Dari Menu Utama, pilih opsi 4

```
[Keluar]
│
├── Tampilkan: "Terima kasih telah menggunakan aplikasi ini!"
│
└── Program berhenti → [END]
```

---

## 📐 Diagram Relasi Antar Flow

```
                    ┌─────────────────────────────────┐
                    │         [STARTUP]                │
                    │  Cek Koneksi → Buka Menu Utama  │
                    └──────────────┬──────────────────┘
                                   │
                    ┌──────────────▼──────────────────┐
                    │          MENU UTAMA              │
                    └──┬────────┬──────────┬──────────┘
                       │        │          │
              Flow 3   │ Flow 4 │  Flow 5  │ Flow 14
               Login   │ Daftar │  Lihat   │ Keluar
                       │        │  Anggota │
          ┌────────────▼─┐      │          │
          │ Cek Role PM  │      │          │
          │ atau MEMBER? │      │          │
          └──┬───────┬───┘      │          │
             │       │          │          │
          PM │  MEMBER│          │          │
             ▼       ▼          │          │
     ┌────────┐ ┌────────┐     │          │
     │ Menu   │ │ Menu   │     │          │
     │  PM    │ │ Member │     │          │
     └───┬────┘ └────┬───┘     │          │
         │           │          │          │
    ┌────┴──────┐  ┌─┴──────────┐         │
    │ Flow 7,8  │  │ Flow 11,12 │         │
    │ 9A-9F     │  │ Flow 13    │         │
    └───────────┘  └────────────┘         │
                                          │
                            ┌─────────────▼─┐
                            │    [END]       │
                            └───────────────┘
```

---

## 📌 Ringkasan Semua Alur

| No | Nama Flow | Aktor | Aksi Utama |
|---|---|---|---|
| 1 | Startup & Koneksi DB | Sistem | Cek koneksi MySQL saat aplikasi dijalankan |
| 2 | Menu Utama | Semua | Navigasi pilihan menu awal |
| 3 | Login | Semua | Autentikasi berdasarkan username & peran |
| 4 | Registrasi | Semua | Daftar akun baru dengan validasi username unik |
| 5 | Tampilkan Anggota | Semua | Lihat seluruh daftar anggota dari database |
| 6 | Menu PM | PM | Navigasi menu Project Manager |
| 7 | Tambah Proyek | PM | Buat proyek baru di database |
| 8 | Tampilkan Proyek | PM | Lihat semua proyek dari database |
| 9 | Kelola Proyek | PM | Masuk ke sub-menu manajemen proyek |
| 9A | Detail Proyek | PM | Lihat anggota dan daftar tugas suatu proyek |
| 9B | Tambah Anggota | PM | Hubungkan member ke suatu proyek |
| 9C | Berikan Tugas | PM | Assign tugas baru ke salah satu anggota proyek |
| 9D | Progress Visual | PM | Tampilkan progress bar ASCII progres proyek |
| 9E | Cetak PDF | PM | Ekspor laporan progres ke file PDF via JasperReports |
| 9F | Hapus Proyek | PM | Hapus proyek beserta seluruh tugas dan relasinya |
| 10 | Menu Member | Member | Navigasi menu anggota |
| 11 | Lihat Tugas Saya | Member | Tampilkan semua tugas yang ditugaskan ke saya |
| 12 | Update Status | Member | Ubah status tugas (TODO → IN_PROGRESS → DONE) |
| 13 | Notifikasi | Member | Cek & tampilkan pengingat deadline ≤ 3 hari (Email + SMS) |
| 14 | Keluar | Semua | Hentikan aplikasi |
