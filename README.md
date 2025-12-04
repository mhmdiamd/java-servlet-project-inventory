# Sistem Manajemen Inventaris

Aplikasi manajemen inventaris berbasis web sederhana.

**Tugas Kuliah Semester 6 Mata Kuliah Pemrograman 2**  
**Oleh: Muhamad Ilham Darmawan**  
**NIM: 221011401327**

## Fitur

### 🔐 Otentikasi & Manajemen Sesi
- Sistem login aman menggunakan form HTML dengan metode POST
- Otentikasi berbasis sesi menggunakan HttpSession API
- Konfigurasi batas waktu sesi (30 menit)
- Rute yang dilindungi dengan filter otentikasi
- Fungsi logout

### 📦 Manajemen Inventaris (Operasi CRUD)
- **Buat (Create)**: Tambah barang inventaris baru dengan validasi
- **Baca (Read)**: Lihat semua barang dalam tabel responsif
- **Perbarui (Update)**: Edit detail barang yang ada
- **Hapus (Delete)**: Hapus barang dengan konfirmasi
- Validasi input untuk semua bidang
- Penanganan kesalahan menggunakan HttpServletResponse.sendError()

### 📊 Pelaporan
- Hasilkan laporan PDF menggunakan JasperReports
- Tata letak laporan profesional dengan header dan footer
- Perhitungan otomatis total nilai inventaris
- Ekspor ke format PDF

### 🎨 Antarmuka Pengguna Modern
- Desain responsif menggunakan Bootstrap 5
- Navigasi yang bersih dan intuitif
- Dashboard dengan statistik
- Peringatan stok rendah
- UI berbasis kartu modern

## Tumpukan Teknologi

- **Backend**: Java Servlets (Jakarta EE 11)
- **Frontend**: JSP dengan JSTL dan Expression Language (EL)
- **Database**: MySQL 8.x dengan JDBC
- **Pelaporan**: JasperReports 6.21.0
- **Alat Build**: Maven
- **Server**: Apache Tomcat 10.x atau yang lebih baru
- **Kerangka UI**: Bootstrap 5.3.0

## Prasyarat

- JDK 17 atau lebih tinggi
- Apache Tomcat 10.x atau yang lebih baru
- MySQL 8.x
- Maven 3.6+

## Instalasi & Pengaturan

### 1. Pengaturan Database

```bash
# Login ke MySQL
mysql -u root -p

# Buat database dan impor skema
source database_schema.sql
source sample_data.sql
```

### 2. Konfigurasi Koneksi Database

Edit `src/main/java/com/mycompany/project/inventory/util/DatabaseConnection.java`:

```java
private static final String DB_URL = "jdbc:mysql://localhost:3306/inventory_db";
private static final String DB_USER = "root";
private static final String DB_PASSWORD = "password_anda";
```

### 3. Build Proyek

```bash
mvn clean package
```

### 4. Deploy ke Tomcat

1. Salin file WAR yang dihasilkan dari `target/project-inventory-1.0-SNAPSHOT.war`
2. Letakkan di direktori `webapps` Tomcat
3. Jalankan server Tomcat
4. Akses aplikasi di: `http://localhost:8080/project-inventory-1.0-SNAPSHOT/`

## Kredensial Default

- **Username**: admin
- **Password**: admin123

## Struktur Proyek

```
project-inventory/
├── src/main/
│   ├── java/com/mycompany/project/inventory/
│   │   ├── controller/          # Servlets (Controllers)
│   │   │   ├── LoginServlet.java
│   │   │   ├── LogoutServlet.java
│   │   │   ├── DashboardServlet.java
│   │   │   ├── ItemListServlet.java
│   │   │   ├── ItemCreateServlet.java
│   │   │   ├── ItemEditServlet.java
│   │   │   ├── ItemDeleteServlet.java
│   │   │   └── ReportServlet.java
│   │   ├── dao/                 # Data Access Objects
│   │   │   ├── UserDAO.java
│   │   │   └── ItemDAO.java
│   │   ├── model/               # Domain Models
│   │   │   ├── User.java
│   │   │   └── Item.java
│   │   ├── filter/              # Filters
│   │   │   └── AuthenticationFilter.java
│   │   └── util/                # Utilities
│   │       └── DatabaseConnection.java
│   └── webapp/
│       ├── WEB-INF/
│       │   ├── web.xml          # Deployment descriptor
│       │   └── reports/
│       │       └── item_report.jrxml
│       ├── includes/            # JSP includes
│       │   ├── header.jsp
│       │   └── footer.jsp
│       ├── items/               # Item management pages
│       │   ├── item-list.jsp
│       │   └── item-form.jsp
│       ├── css/
│       │   └── styles.css
│       ├── login.jsp
│       ├── dashboard.jsp
│       └── error.jsp
├── database_schema.sql          # Database DDL
├── sample_data.sql              # Sample data DML
├── pom.xml                      # Maven configuration
└── README.md
```

## Penggunaan

### Login
1. Buka URL aplikasi
2. Masukkan username dan password
3. Klik "Login"

### Kelola Barang
1. Klik "Items" di menu navigasi
2. Gunakan "Add New Item" untuk membuat barang baru
3. Klik ikon edit untuk mengubah barang
4. Klik ikon hapus untuk menghapus barang

### Hasilkan Laporan
1. Klik "Reports" di menu navigasi
2. PDF akan dibuat dan diunduh secara otomatis

## Arsitektur MVC

Aplikasi ini mengikuti pola arsitektur MVC (Model-View-Controller):

- **Model**: `User.java`, `Item.java` - Mewakili entitas bisnis
- **View**: File JSP - Menampilkan data kepada pengguna
- **Controller**: Kelas Servlet - Menangani permintaan dan mengoordinasikan antara Model dan View
- **DAO**: Data Access Objects - Menangani operasi database

## Skema Database

### Tabel Users
- `id`: Primary key
- `username`: Username unik
- `password`: Password pengguna (teks biasa untuk demo)
- `full_name`: Nama lengkap pengguna
- `role`: Peran pengguna (ADMIN/USER)
- `created_at`: Timestamp

### Tabel Items
- `id`: Primary key
- `item_code`: Kode barang unik
- `item_name`: Nama barang
- `category`: Kategori barang
- `quantity`: Jumlah stok
- `unit_price`: Harga per unit
- `description`: Deskripsi barang
- `created_at`: Timestamp pembuatan
- `updated_at`: Timestamp pembaruan terakhir

## Lisensi

Proyek ini dibuat untuk tujuan pendidikan.

## Penulis

Dibuat sebagai demonstrasi arsitektur Java Servlet MVC dengan JDBC, JSP, dan JasperReports.
