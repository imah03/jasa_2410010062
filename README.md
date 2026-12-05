# jasa_2410010062

Aplikasi desktop berbasis **Java Swing** untuk mengelola data usaha jasa (pelanggan, paket layanan, transaksi, dan detail transaksi) dengan database **MySQL**. Dibuat dengan NetBeans (Ant) sebagai tugas praktikum Pemrograman Berorientasi Objek.

## Fitur

Aplikasi memiliki halaman utama dengan lima menu, dan masing-masing menyediakan operasi **CRUD** (tambah, cari, ubah, hapus) lewat tabel data:

| Menu | Keterangan |
|------|------------|
| Data Users | Pengelolaan akun pengguna (username, no. telp, password, nama, role) |
| Data Pelanggan | Pengelolaan data pelanggan (kode, nama, jenis kelamin, no. telp, alamat) |
| Data Paket | Pengelolaan paket layanan (nama paket, harga) |
| Data Transaksi | Pencatatan transaksi (kode, tanggal, total bayar, status, pelanggan, user, waktu selesai) |
| Data Detail Transaksi | Rincian paket pada tiap transaksi (paket, jumlah, subtotal) |

Fitur tambahan di lapisan data:

- Pengecekan duplikasi data sebelum simpan dan ubah
- Query menggunakan `PreparedStatement`
- Hapus transaksi otomatis menghapus detailnya (`ON DELETE CASCADE`)

## Teknologi

- Java (Swing / GUI Builder NetBeans), `javac.source` / `javac.target` = 25
- MySQL, dengan driver `mysql-connector-java-5.1.23-bin.jar`
- Apache NetBeans (proyek Ant)

## Struktur Proyek

```
jasa_2410010062/
├── src/
│   ├── CRUD/CRUD.java              # Koneksi database dan semua operasi CRUD
│   ├── frame/
│   │   ├── frameUtama.java         # Halaman utama (menu navigasi)
│   │   ├── frameUsers.java
│   │   ├── framePelanggan.java
│   │   ├── framePaket.java
│   │   ├── frameTransaksi.java
│   │   └── frameDetailTransaksi.java
│   └── praktekpbo2/Praktekpbo2.java  # Class main (entry point)
├── nbproject/                      # Konfigurasi proyek NetBeans
├── build.xml
└── manifest.mf
```

## Prasyarat

- JDK (sesuai pengaturan proyek, yaitu versi 25; ubah di *Project Properties → Sources* bila JDK Anda berbeda)
- MySQL Server (XAMPP/Laragon juga bisa)
- Apache NetBeans
- MySQL Connector/J 5.1.x

## Cara Menjalankan

1. **Clone repository**
   ```bash
   git clone https://github.com/imah03/jasa_2410010062.git
   ```
2. **Buat database** bernama `jasa_2410010062` di MySQL, lalu buat tabelnya (lihat [Skema Database](#skema-database)).
3. **Buka proyek** di NetBeans (*File → Open Project*).
4. **Tambahkan library MySQL Connector/J** ke proyek: klik kanan *Libraries → Add JAR/Folder*, lalu pilih `mysql-connector-java-5.1.23-bin.jar`. Path jar di `project.properties` masih menunjuk ke komputer pembuat, jadi perlu diganti.
5. **Sesuaikan koneksi** bila perlu di `src/CRUD/CRUD.java`:
   ```java
   private String username = "root";
   private String password = "";
   private String urlDatabase = "jdbc:mysql://localhost:3306/jasa_2410010062";
   ```
6. **Jalankan** class `praktekpbo2.Praktekpbo2` (klik kanan file → *Run File*, atau `Shift+F6`).

> Catatan: `main.class` di `nbproject/project.properties` masih bernilai `jasa_2410010062.Jasa_2410010062`, yaitu class yang tidak ada. Jika tombol *Run Project* gagal, set *Main Class* ke `praktekpbo2.Praktekpbo2` di *Project Properties → Run*.

## Skema Database

Skema di bawah disusun dari query pada `CRUD.java`. Sesuaikan tipe data dengan database yang Anda pakai.

```sql
CREATE DATABASE IF NOT EXISTS jasa_2410010062;
USE jasa_2410010062;

CREATE TABLE users (
  user_id  INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50) NOT NULL UNIQUE,
  no_telp  VARCHAR(20),
  password VARCHAR(255) NOT NULL,
  name     VARCHAR(100),
  role     VARCHAR(30)
);

CREATE TABLE pelanggan (
  id_pelanggan           INT AUTO_INCREMENT PRIMARY KEY,
  kode_pelanggan         VARCHAR(20) NOT NULL UNIQUE,
  nama_pelanggan         VARCHAR(100) NOT NULL,
  jenis_kelamin_pelanggan VARCHAR(20),
  no_telp_pelanggan      VARCHAR(20),
  alamat_pelanggan       TEXT
);

CREATE TABLE paket (
  id_paket    INT AUTO_INCREMENT PRIMARY KEY,
  nama_paket  VARCHAR(100) NOT NULL,
  harga_paket DECIMAL(12,2) NOT NULL
);

CREATE TABLE transaksi (
  id_trx       INT AUTO_INCREMENT PRIMARY KEY,
  kode_trx     VARCHAR(30) NOT NULL UNIQUE,
  tgl_trx      DATETIME NOT NULL,
  total_bayar  DECIMAL(12,2),
  status       VARCHAR(30),
  id_pelanggan INT,
  user_id      INT,
  trx_selesai  DATETIME NULL,
  FOREIGN KEY (id_pelanggan) REFERENCES pelanggan(id_pelanggan),
  FOREIGN KEY (user_id) REFERENCES users(user_id)
);

CREATE TABLE detail_transaksi (
  detail_id INT AUTO_INCREMENT PRIMARY KEY,
  id_trx    INT,
  id_paket  INT,
  jumlah    INT NOT NULL,
  sub_total DECIMAL(12,2),
  FOREIGN KEY (id_trx)   REFERENCES transaksi(id_trx) ON DELETE CASCADE,
  FOREIGN KEY (id_paket) REFERENCES paket(id_paket)
);
```

## Catatan

- Password pengguna saat ini disimpan sebagai teks biasa. Untuk penggunaan nyata, gunakan hash (misalnya bcrypt).
- Beberapa pencarian di form dan method `save...` di `CRUD.java` masih menyusun SQL dengan penggabungan string, sehingga rentan SQL injection. Gunakan `PreparedStatement` seperti pada method `simpan...`.

## Penulis

**Rahimah** — NIM 2410010062
