# Inventory Management System

A simple web-based inventory management application By Muhamad Ilham Darmawan

## Features

### 🔐 Authentication & Session Management
- Secure login system using HTML forms with POST method
- Session-based authentication using HttpSession API
- Session timeout configuration (30 minutes)
- Protected routes with authentication filter
- Logout functionality

### 📦 Inventory Management (CRUD Operations)
- **Create**: Add new inventory items with validation
- **Read**: View all items in a responsive table
- **Update**: Edit existing item details
- **Delete**: Remove items with confirmation
- Input validation for all fields
- Error handling using HttpServletResponse.sendError()

### 📊 Reporting
- Generate PDF reports using JasperReports
- Professional report layout with headers and footers
- Automatic calculation of total inventory value
- Export to PDF format

### 🎨 Modern User Interface
- Responsive design using Bootstrap 5
- Clean and intuitive navigation
- Dashboard with statistics
- Low stock alerts
- Modern card-based UI

## Technology Stack

- **Backend**: Java Servlets (Jakarta EE 11)
- **Frontend**: JSP with JSTL and Expression Language (EL)
- **Database**: MySQL 8.x with JDBC
- **Reporting**: JasperReports 6.21.0
- **Build Tool**: Maven
- **Server**: Apache Tomcat 10.x or newer
- **UI Framework**: Bootstrap 5.3.0

## Prerequisites

- JDK 17 or higher
- Apache Tomcat 10.x or newer
- MySQL 8.x
- Maven 3.6+

## Installation & Setup

### 1. Database Setup

```bash
# Login to MySQL
mysql -u root -p

# Create database and import schema
source database_schema.sql
source sample_data.sql
```

### 2. Configure Database Connection

Edit `src/main/java/com/mycompany/project/inventory/util/DatabaseConnection.java`:

```java
private static final String DB_URL = "jdbc:mysql://localhost:3306/inventory_db";
private static final String DB_USER = "root";
private static final String DB_PASSWORD = "your_password";
```

### 3. Build the Project

```bash
mvn clean package
```

### 4. Deploy to Tomcat

1. Copy the generated WAR file from `target/project-inventory-1.0-SNAPSHOT.war`
2. Place it in Tomcat's `webapps` directory
3. Start Tomcat server
4. Access the application at: `http://localhost:8080/project-inventory-1.0-SNAPSHOT/`

## Default Credentials

- **Username**: admin
- **Password**: admin123

## Project Structure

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

## Usage

### Login
1. Navigate to the application URL
2. Enter username and password
3. Click "Login"

### Manage Items
1. Click "Items" in the navigation menu
2. Use "Add New Item" to create items
3. Click edit icon to modify items
4. Click delete icon to remove items

### Generate Reports
1. Click "Reports" in the navigation menu
2. PDF will be automatically generated and downloaded

## MVC Architecture

This application follows the MVC (Model-View-Controller) pattern:

- **Model**: `User.java`, `Item.java` - Represent business entities
- **View**: JSP files - Present data to users
- **Controller**: Servlet classes - Handle requests and coordinate between Model and View
- **DAO**: Data Access Objects - Handle database operations

## Database Schema

### Users Table
- `id`: Primary key
- `username`: Unique username
- `password`: User password (plain text for demo)
- `full_name`: User's full name
- `role`: User role (ADMIN/USER)
- `created_at`: Timestamp

### Items Table
- `id`: Primary key
- `item_code`: Unique item code
- `item_name`: Item name
- `category`: Item category
- `quantity`: Stock quantity
- `unit_price`: Price per unit
- `description`: Item description
- `created_at`: Creation timestamp
- `updated_at`: Last update timestamp

## License

This project is created for educational purposes.

## Author

Created as a demonstration of Java Servlet MVC architecture with JDBC, JSP, and JasperReports.
