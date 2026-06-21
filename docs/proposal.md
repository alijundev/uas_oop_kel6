## PROPOSAL DAN ANALISIS KEBUTUHAN

## SISTEM MANAJEMEN PROYEK KELOMPOK

## KELOMPOK 6:

## SITI SURTI F1G1240 77

## SULFIKAR F1G1240 52

## JESITA APRIMESTI F1G1240 32

## ALIFAH LAUTHFIYAH NURWASILAH F1G1240 02

## MUH DARUL IKRAM F1G1240 67

## MUHAMMAD ZAHRAN F1G1240 70

## PROGRAM STUDI ILMU KOMPUTER

## FAKULTAS MATEMATIKA DAN ILMU PENGETAHUAN ALAM

## UNIVERSITAS HALU OLEO

## 2026


# PROPOSAL DAN ANALISIS KEBUTUHAN

## JUDUL PROJECT

Sistem Manajemen Proyek Kelompok

**DESKRIPSI SINGKAT APLIKASI**

Tujuan aplikasi ini adalah untuk membantu mahasiswa atau tim mengelola proyek
kelompok. Membuat proyek, menambahkan anggota, menetapkan tugas, melacak
kemajuan, dan menyimpan catatan pekerjaan dimiliki oleh pengguna. Selain itu,
sistem ini memungkinkan pemberitahuan otomatis mengenai tenggat waktu tugas
yang akan datang.

**FITUR UTAMA APLIKASI**

1. Manajemen Proyek: Membuat, mengedit, dan menghapus proyek.
2. Manajemen Anggota: Menambahkan dan menghapus anggota proyek.
3. Manajemen Tugas: Menetapkan, mengubah status, dan memantau tugas
    anggota.
4. Notifikasi/Tenggat Waktu: Mengingatkan anggota tentang tugas yang akan
    datang.
5. Laporan Progres: Menampilkan status keseluruhan proyek secara visual (misal:
    progress bar atau grafik).

**DAFTAR CLASS AWAL YANG DIRENCANAKAN (MINIMAL 5 CLASS)**

1. Project: Menyimpan informasi proyek dan daftar tugas.
2. Member: Menyimpan informasi anggota tim.
3. Task: Menyimpan informasi tugas, status, dan tenggat waktu.
4. Notification: Mengatur pengiriman pengingat untuk tugas.
5. ProjectManager: Mengelola proyek, anggota, dan tugas.


## PEMBAGIAN TUGAS ANGGOTA KELOMPOK

```
Nama Anggota NIM Tugas
Siti Surti F1G124077 Analisis kebutuhan dan
membuat proposal awal
Alifah Lauthfiyah
Nurwasilah
```
```
F1G124002 Desain class diagram dan
diagram OOP
Jesita Aprimesti F1G1240 32 Implementasi class
Project dan Member
Sulfikar F1G1240 52 Implementasi class Task
dan Notification
Muhammad Zahran F1G1240 70 Implementasi class
Project Manager dan
integrasi sistem
Muh Darul Ikram F1G1240 67 Testing, debugging, dan
dokumentasi laporan
proyek
```

# DESAIN CLASS DAN DIAGRAM OOP

## CLASS DIAGRAM SEDERHANA

## DAFTAR ATRIBUT DAN METHOD TIAP CLASS

1) Class Member
Atribut:

- id : int
- name : String
- role : String
Method:
- updateInfo()
Fungsi: Class Member digunakan untuk menyimpan informasi anggota yang
terlibat dalam proyek.

2) Class ProjectManager
Atribut:

- projects[] : List


Method:

- createProject()
- assignTask()
Fungsi: Class ProjectManager berperan sebagai pengelola utama yang bertugas
membuat proyek dan mendistribusikan tugas kepada anggota.

3) Class Project
Atribut:

- id : int
- name : String
- description : String
- members[] : List
Method:
- addMember()
- addTask()
Fungsi: Class Project digunakan untuk menyimpan informasi proyek serta
mengelola anggota dan tugas yang berada dalam proyek tersebut.

4) Class Task
Atribut:

- id : int
- title : String
- deadline : Date
- status : String
Method:
- updateStatus()
Fungsi: Class Task digunakan untuk menyimpan informasi tugas yang harus
diselesaikan dalam suatu proyek.


5) Class Notification
Atribut:

- message : String
- task : Task
Method:
- sendReminder()
Fungsi: Class Notification digunakan untuk memberikan pengingat kepada anggota
terkait tugas dan tenggat waktu yang telah ditentukan.

**RELASI ANTAR CLASS**
Berdasarkan class diagram yang telah dibuat, relasi antar class pada Sistem
Manajemen Proyek Kelompok adalah sebagai berikut:
1) Project memiliki banyak Task dan Member (One-to-Many) karena satu proyek
dapat terdiri dari banyak tugas dan melibatkan banyak anggota.
2) ProjectManager mengelola banyak Project (One-to-Many) karena satu
ProjectManager dapat membuat dan mengelola beberapa proyek.
3) Task dapat memiliki satu Member sebagai penanggung jawab (Many-to-One)
karena beberapa tugas dapat ditugaskan kepada satu anggota tertentu.
4) Notification terkait dengan Task (One-to-One) karena setiap notifikasi dibuat
untuk mengingatkan suatu tugas tertentu.

**RENCANA PENERAPAN KONSEP OOP***
1) Inheritance
Class Notification dapat memiliki subclass seperti EmailNotification atau
SMSNotification. Dengan inheritance, class turunan dapat mewarisi atribut dan
method dari class induknya.
2) Interface/Abstract Class
Interface INotifiable digunakan pada class Notification dengan method
sendReminder(). Interface ini berfungsi sebagai standar bagi setiap jenis notifikasi
yang akan dibuat.


3) Polymorphism
Method sendReminder() dapat diimplementasikan secara berbeda pada
setiap subclass, seperti EmailNotification dan SMSNotification, sesuai dengan
mekanisme pengiriman notifikasi yang digunakan.
4) Encapsulation
Atribut seperti status pada class Task disembunyikan (private) dan hanya
dapat diakses melalui method getter dan setter untuk menjaga integritas serta
keamanan data.


