📚 Library Management System

A desktop-based **Library Management System** developed using **Java Swing** and **MySQL** to automate core library operations such as managing books, issuing books, returning books, and tracking real-time availability.

🚀 Features
- Add new books with complete details  
- Issue books to students with validation  
- Return issued books and update availability  
- Prevent duplicate book issuance  
- Real-time dashboard showing:
  - Total books
  - Issued books
  - Available books  
- Search books using serial number  
- Light/Dark theme support  

🛠️ Technologies Used
- **Java (Core Java)**
- **Java Swing** – GUI development  
- **JDBC** – Database connectivity  
- **MySQL** – Backend database  
- **VS Code** – Development environment  

🧠 DSA Concepts Used
- Arrays – handling fixed input data  
- ArrayList – managing dynamic records  
- Linear Search – searching books by serial number  
- Conditional Logic – validation and availability checks  
- State Management – tracking issued and available books  
- Event Handling – managing user actions  

🗂️ Project Structure
LibraryManagementSystem/
│
├── src/
│ └── com/library/
│ ├── config/
│ │ ├── DatabaseConfig.java
│ │ └── DatabaseConnection.java
│ │
│ ├── dao/
│ │ ├── BookDAO.java
│ │ └── IssuedBookDAO.java
│ │
│ ├── model/
│ │ ├── Book.java
│ │ └── IssuedBook.java
│ │
│ ├── ui/
│ │ ├── DashboardView.java
│ │ ├── AddBookView.java
│ │ ├── IssueBookView.java
│ │ ├── ReturnBookView.java
│ │ ├── BookTableModel.java
│ │ ├── IssuedBookTableModel.java
│ │ └── ThemeManager.java
│ │
│ └── Main.java
│
├── init.sql
├── .gitignore
└── README.md

⚙️ Setup Instructions

1️⃣ Database Setup
1. Open **MySQL**
2. Create a database:
   CREATE DATABASE library_db;
3. Run the SQL script:

2️⃣ Update Database Credentials
In DatabaseConfig.java, update:
DB_URL = "jdbc:mysql://localhost:3306/library_db";
USERNAME = "your_mysql_username";
PASSWORD = "your_mysql_password";
  source init.sql;

3️⃣ Run the Application
Open the project in VS Code
Run Main.java
The dashboard window will launch
