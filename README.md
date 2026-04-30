# 🧾 Digital Evidence Management System

(Java Swing + JDBC + MySQL)

## 📌 Project Overview

The **Digital Evidence Management System** is a desktop-based application designed to manage and track digital evidence records efficiently. It is developed using **Java Swing** for the graphical user interface, **JDBC** for database connectivity, and **MySQL** as the backend database.

This system allows users to store, view, update, and delete evidence records associated with different cases in a simple and structured way.

---

## 🚀 Key Features

* 📂 Add new evidence records
* 📋 View all stored evidence
* 🔄 Update evidence status (Stored / In Review / Closed)
* ❌ Delete evidence records
* 🔄 Automatic UI refresh after each operation

---

## 🛠️ Tech Stack

* **Java (Swing)** → GUI development
* **JDBC** → Database connectivity
* **MySQL** → Data storage

---

## 📁 Project Structure

```id="1x4xhj"
DBConnection.java   → Handles database connection  
Dashboard.java      → Main interface  
AddEvidence.java    → Add evidence  
ViewEvidence.java   → View evidence records  
UpdateStatus.java   → Update evidence status  
DeleteEvidence.java → Delete evidence  
Main.java           → Entry point  
```

---

## 🗄️ Database Configuration

```sql id="3d3r7o"
CREATE DATABASE evidence_db;
USE evidence_db;

CREATE TABLE evidence (
    id INT PRIMARY KEY,
    case_id INT,
    description VARCHAR(255),
    status VARCHAR(50)
);
```

---

## ▶️ How to Run the Project

1. Install and start MySQL server
2. Create the database using the SQL commands above
3. Add **MySQL Connector/J** to your Java project
4. Update database credentials in `DBConnection.java`
5. Compile and run `Main.java`

---

## 💾 Backup & Restore

### Export Database

```id="q7s7zn"
mysqldump -u root -p evidence_db > evidence_db.sql
```

### Import Database

```id="bzv2mw"
mysql -u root -p evidence_db < evidence_db.sql
```

---

## ⚠️ Important Notes

* Ensure MySQL server is running before executing the application
* Default username is `root` (update password if required)
* This system stores metadata only (no file upload support)

---

## 🎯 Future Improvements

* 📁 Add file upload and storage system
* 🔐 Implement user authentication and roles
* 📊 Improve UI using JTable
* 🔗 Link evidence to detailed case records

---

## 👨‍💻 Author

Digital Evidence Management System
Developed using Java Swing, JDBC, and MySQL
