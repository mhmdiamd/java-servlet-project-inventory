# Dokumentasi Sistem Manajemen Inventaris

## 1. Deskripsi Aplikasi
**Sistem Manajemen Inventaris** adalah aplikasi berbasis web yang dirancang untuk membantu bisnis mengelola inventaris mereka secara efisien. Aplikasi ini memungkinkan pengguna untuk melacak barang, mengelola kategori, dan memantau tingkat stok. Sistem ini menyediakan antarmuka yang ramah pengguna untuk melakukan operasi CRUD (Buat, Baca, Perbarui, Hapus) pada barang inventaris.

**Fitur Utama:**
*   **Otentikasi Pengguna**: Login aman untuk akses resmi.
*   **Dashboard**: Ringkasan total barang, peringatan stok rendah, dan aktivitas terbaru.
*   **Manajemen Barang**: Tambah, edit, hapus, dan lihat barang inventaris.
*   **Manajemen Kategori**: Mengatur barang ke dalam kategori tertentu (Elektronik, Perlengkapan Kantor, Furnitur, dll.).
*   **Pencarian**: Temukan barang dengan cepat berdasarkan kode atau nama.
*   **Pelaporan**: Hasilkan laporan PDF tentang status inventaris saat ini.
*   **Peringatan Stok Rendah**: Indikator visual untuk barang yang stoknya menipis.

**Teknologi yang Digunakan:**
*   **Backend**: Java Servlets, JSP, JDBC, MySQL
*   **Frontend**: HTML5, CSS3, Bootstrap 5, JavaScript
*   **Alat Build**: Maven
*   **Kontainerisasi**: Docker & Docker Compose

---

## 2. Diagram UML (Skrip Prompting)

Anda dapat menggunakan skrip berikut dengan [Mermaid.js](https://mermaid.js.org/) untuk menghasilkan diagram UML.

### Diagram Use Case
```mermaid
usecaseDiagram
    actor "Admin Sistem" as Admin

    package "Sistem Manajemen Inventaris" {
        usecase "Login" as UC1
        usecase "Lihat Dashboard" as UC2
        usecase "Kelola Barang" as UC3
        usecase "Kelola Kategori" as UC4
        usecase "Hasilkan Laporan" as UC5
        usecase "Cari Barang" as UC6
        usecase "Logout" as UC7
    }

    Admin --> UC1
    Admin --> UC2
    Admin --> UC3
    Admin --> UC4
    Admin --> UC5
    Admin --> UC6
    Admin --> UC7

    UC3 ..> UC6 : <<include>>
```

### Diagram Class
```mermaid
classDiagram
    class User {
        -int id
        -String username
        -String password
        +login()
        +logout()
    }

    class Category {
        -int id
        -String name
        -String description
        +getId()
        +getName()
        +getDescription()
    }

    class Item {
        -int id
        -String itemCode
        -String itemName
        -int categoryId
        -String categoryName
        -int quantity
        -BigDecimal unitPrice
        -String description
        -LocalDateTime createdAt
        -LocalDateTime updatedAt
        +isValid()
        +getValidationError()
    }

    class DatabaseConnection {
        +getConnection() Connection
    }

    class UserDAO {
        +authenticateUser(String username, String password) User
    }

    class CategoryDAO {
        +getAllCategories() List~Category~
        +getCategoryById(int id) Category
    }

    class ItemDAO {
        +getAllItems() List~Item~
        +getItemById(int id) Item
        +createItem(Item item) boolean
        +updateItem(Item item) boolean
        +deleteItem(int id) boolean
        +searchItems(String query) List~Item~
        +getTotalItemCount() int
        +getLowStockItemCount() int
    }

    class LoginServlet {
        +doGet()
        +doPost()
    }

    class ItemListServlet {
        +doGet()
    }

    class ItemCreateServlet {
        +doGet()
        +doPost()
    }

    class ItemEditServlet {
        +doGet()
        +doPost()
    }

    class ItemDeleteServlet {
        +doPost()
    }

    class ReportServlet {
        +doGet()
    }

    UserDAO ..> DatabaseConnection
    CategoryDAO ..> DatabaseConnection
    ItemDAO ..> DatabaseConnection
    
    LoginServlet ..> UserDAO
    ItemListServlet ..> ItemDAO
    ItemCreateServlet ..> ItemDAO
    ItemCreateServlet ..> CategoryDAO
    ItemEditServlet ..> ItemDAO
    ItemEditServlet ..> CategoryDAO
    ItemDeleteServlet ..> ItemDAO
    ReportServlet ..> ItemDAO
    
    Item "1" -- "1" Category : belongs to
```

---

## 3. Struktur Folder Aplikasi
```
project-inventory/
├── docker-compose.yml          # Konfigurasi layanan Docker
├── database_schema.sql         # Definisi tabel database
├── sample_data.sql             # Populasi data awal
├── pom.xml                     # Dependensi Maven
├── README.md                   # Tinjauan proyek dan pengaturan
├── DOCUMENTATION.md            # Dokumentasi terperinci
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── mycompany/
        │           └── project/
        │               └── inventory/
        │                   ├── controller/     # Servlet (Controller)
        │                   │   ├── ItemCreateServlet.java
        │                   │   ├── ItemDeleteServlet.java
        │                   │   ├── ItemEditServlet.java
        │                   │   ├── ItemListServlet.java
        │                   │   ├── LoginServlet.java
        │                   │   ├── LogoutServlet.java
        │                   │   └── ReportServlet.java
        │                   ├── dao/            # Data Access Objects
        │                   │   ├── CategoryDAO.java
        │                   │   ├── ItemDAO.java
        │                   │   └── UserDAO.java
        │                   ├── model/          # POJO (Model)
        │                   │   ├── Category.java
        │                   │   ├── Item.java
        │                   │   └── User.java
        │                   └── util/           # Utilitas
        │                       ├── AuthenticationFilter.java
        │                       └── DatabaseConnection.java
        ├── resources/
        │   └── logging.properties
        └── webapp/
            ├── css/
            │   └── styles.css      # Gaya kustom
            ├── includes/           # Fragmen JSP bersama
            │   ├── footer.jsp
            │   └── header.jsp
            ├── items/              # Tampilan terkait barang
            │   ├── item-form.jsp
            │   └── item-list.jsp
            ├── WEB-INF/
            │   ├── reports/        # Template JasperReports
            │   │   └── item_report.jrxml
            │   └── web.xml         # Deskriptor penyebaran
            ├── dashboard.jsp       # Dashboard utama
            └── login.jsp           # Halaman login
```

---

## 4. Penjelasan Arsitektur MVC
Aplikasi ini mengikuti pola arsitektur **Model-View-Controller (MVC)** untuk memisahkan kepentingan dan memastikan kemudahan pemeliharaan.

### **Model (Lapisan Data)**
*   **Tanggung Jawab**: Mewakili data dan logika bisnis. Menangani interaksi database.
*   **Komponen**:
    *   **POJO (`Item.java`, `Category.java`, `User.java`)**: Objek Java biasa yang mewakili entitas database.
    *   **DAO (`ItemDAO.java`, `CategoryDAO.java`, `UserDAO.java`)**: Objek Akses Data yang mengenkapsulasi kueri SQL dan operasi database menggunakan JDBC.
    *   **Database**: Database MySQL yang berjalan dalam kontainer Docker.

### **View (Lapisan Presentasi)**
*   **Tanggung Jawab**: Menampilkan data kepada pengguna dan menangkap input pengguna.
*   **Komponen**:
    *   **File JSP (`item-list.jsp`, `item-form.jsp`, `dashboard.jsp`)**: Halaman JavaServer yang merender HTML secara dinamis menggunakan JSTL (JavaServer Pages Standard Tag Library) dan Expression Language (EL).
    *   **CSS/Bootstrap**: Menangani gaya dan tata letak responsif.

### **Controller (Lapisan Logika)**
*   **Tanggung Jawab**: Menangani permintaan pengguna, memproses data menggunakan Model, dan memilih View yang sesuai untuk dirender.
*   **Komponen**:
    *   **Servlet (`ItemListServlet`, `ItemCreateServlet`, `ItemEditServlet`, dll.)**: Kelas Java yang dianotasi dengan `@WebServlet`. Mereka mencegat permintaan HTTP (GET/POST), berinteraksi dengan DAO untuk mengambil atau memodifikasi data, mengatur atribut permintaan, dan meneruskan kontrol ke halaman JSP atau mengalihkan URL.

**Contoh Alur (Menambah Barang):**
1.  **Pengguna** mengklik "Tambah Barang" (Permintaan -> `ItemCreateServlet` GET).
2.  **Controller** (`ItemCreateServlet`) mengambil kategori dari `CategoryDAO` dan meneruskan ke `item-form.jsp`.
3.  **View** (`item-form.jsp`) menampilkan formulir dengan dropdown kategori.
4.  **Pengguna** mengisi formulir dan mengirimkan (Permintaan -> `ItemCreateServlet` POST).
5.  **Controller** menerima data, membuat objek `Item`, dan memanggil `ItemDAO.createItem()`.
6.  **Model** (`ItemDAO`) mengeksekusi kueri SQL `INSERT`.
7.  **Controller** mengalihkan ke daftar barang setelah berhasil.

---

## 5. Skrip Database

### DDL (Data Definition Language)
Gunakan skrip ini untuk membuat struktur database.
```sql
-- Create categories table
CREATE TABLE categories (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE,
    description TEXT
);

-- Create items table with foreign key to categories
CREATE TABLE items (
    id INT AUTO_INCREMENT PRIMARY KEY,
    item_code VARCHAR(50) NOT NULL UNIQUE,
    item_name VARCHAR(100) NOT NULL,
    category_id INT NOT NULL,
    quantity INT NOT NULL DEFAULT 0,
    unit_price DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (category_id) REFERENCES categories(id),
    INDEX idx_item_code (item_code),
    INDEX idx_category_id (category_id),
    CONSTRAINT chk_quantity CHECK (quantity >= 0),
    CONSTRAINT chk_unit_price CHECK (unit_price >= 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Create users table
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
```

### DML (Data Manipulation Language)
Gunakan skrip ini untuk mengisi data awal.
```sql
-- Insert Categories
INSERT INTO categories (id, name, description) VALUES
(1, 'Electronics', 'Electronic devices and accessories'),
(2, 'Office Supplies', 'Stationery and office consumables'),
(3, 'Furniture', 'Office furniture and equipment');

-- Insert Items
INSERT INTO items (item_code, item_name, category_id, quantity, unit_price, description) VALUES
('ELEC-001', 'Laptop Dell Inspiron 15', 1, 25, 8500000.00, 'Intel Core i5, 8GB RAM, 512GB SSD'),
('OFF-001', 'Printer HP LaserJet', 2, 15, 3500000.00, 'Monochrome laser printer'),
('FURN-001', 'Office Chair Ergonomic', 3, 40, 1500000.00, 'Adjustable height, lumbar support');

-- Insert Admin User
INSERT INTO users (username, password) VALUES ('admin', 'admin123');
```
