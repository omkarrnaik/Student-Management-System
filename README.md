# 🎓 Student Management System

A beginner-friendly Java Swing + MySQL CRUD application.

---

## 📁 Project Structure

```
StudentManagementSystem/
├── src/
│   ├── DBConnection.java   ← JDBC connection setup
│   ├── Student.java        ← Model / POJO class
│   ├── StudentDAO.java     ← CRUD database operations
│   └── StudentUI.java      ← Swing GUI + main()
├── database/
│   └── schema.sql          ← MySQL schema + sample data
├── lib/
│   └── mysql-connector-j-8.0.33.jar   ← (you place it here)
└── README.md
```

---

## 🔧 STEP-BY-STEP SETUP (Start to Finish)

---

### STEP 1 — Install MySQL

#### Windows
1. Download MySQL Installer from https://dev.mysql.com/downloads/installer/
2. Run installer → choose "Developer Default" → click Next → Execute
3. Set a root password (remember it!)
4. Finish installation

#### macOS
```bash
brew install mysql
brew services start mysql
mysql_secure_installation   # set root password
```

#### Linux (Ubuntu/Debian)
```bash
sudo apt update
sudo apt install mysql-server -y
sudo systemctl start mysql
sudo mysql_secure_installation   # set root password
```

---

### STEP 2 — Import the Database

Open your terminal / MySQL command line and run:

```bash
mysql -u root -p
```

Enter your password, then paste:

```sql
SOURCE /full/path/to/StudentManagementSystem/database/schema.sql;
```

**OR** run directly from terminal:

```bash
mysql -u root -p < /path/to/StudentManagementSystem/database/schema.sql
```

Verify:
```sql
USE student_db;
SHOW TABLES;       -- should show: students
SELECT * FROM students;
```

---

### STEP 3 — Download MySQL JDBC Driver

1. Go to: https://dev.mysql.com/downloads/connector/j/
2. Select **Platform Independent** → Download ZIP
3. Extract the ZIP → find **mysql-connector-j-8.0.33.jar**
4. Copy the JAR into the `lib/` folder of this project

**OR use Maven** (if your project uses Maven/Gradle):

```xml
<!-- pom.xml -->
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <version>8.0.33</version>
</dependency>
```

---

### STEP 4 — Configure Database Password

Open `src/DBConnection.java` and update line 7:

```java
private static final String PASSWORD = "root";   // ← put YOUR MySQL password here
```

Also update USERNAME if different from "root".

---

### STEP 5 — Compile and Run

#### 🟦 Using VS Code

1. Install **Extension Pack for Java** from Extensions panel
2. Open the `StudentManagementSystem` folder
3. Add the JAR to `.vscode/settings.json`:

```json
{
    "java.project.referencedLibraries": [
        "lib/mysql-connector-j-8.0.33.jar"
    ]
}
```

4. Open `StudentUI.java` → Click **▶ Run** button (top right)

#### 🟧 Using IntelliJ IDEA

1. **File → Open** → select `StudentManagementSystem` folder
2. **File → Project Structure → Libraries → + → Java**
3. Browse to `lib/mysql-connector-j-8.0.33.jar` → OK → Apply
4. Right-click `StudentUI.java` → **Run 'StudentUI.main()'**

#### ⬛ Using Terminal (Manual Compile)

```bash
# Go to project root
cd StudentManagementSystem

# Compile (Linux/macOS)
javac -cp "lib/mysql-connector-j-8.0.33.jar" -d out src/DBConnection.java src/Student.java src/StudentDAO.java src/StudentUI.java

# Run
java -cp "out:lib/mysql-connector-j-8.0.33.jar" StudentUI
```

```cmd
:: Windows (use semicolons)
javac -cp "lib\mysql-connector-j-8.0.33.jar" -d out src\DBConnection.java src\Student.java src\StudentDAO.java src\StudentUI.java
java -cp "out;lib\mysql-connector-j-8.0.33.jar" StudentUI
```

---

## 🖥️ What You See & Do

### Input (Form Fields)
| Field      | Example Value            |
|------------|--------------------------|
| Name       | Omkar Sharma             |
| Roll No    | 101                      |
| Course     | Artificial Intelligence  |
| Marks      | 85                       |

### Buttons
| Button    | Action                                         |
|-----------|------------------------------------------------|
| ➕ Add    | Inserts new student into database              |
| ✏️ Update | Updates selected student (click row first)     |
| 🗑️ Delete | Deletes selected student (with confirmation)   |
| 🔄 Refresh| Reloads table from database                   |
| 🧹 Clear  | Clears form fields                             |

### Output
- **Success**: Green popup "✅ Student added/updated/deleted successfully!"
- **Error**: Red popup "❌ Failed to ..."
- **Validation**: Yellow popup for empty fields or invalid marks
- **JTable**: Live table showing all students from database

---

## ❌ Common Errors & Fixes

### Error: `ClassNotFoundException: com.mysql.cj.jdbc.Driver`
**Cause**: JDBC JAR not in classpath  
**Fix**: Make sure `mysql-connector-j-8.0.33.jar` is in `lib/` and added to project classpath

---

### Error: `Communications link failure` / `Connection refused`
**Cause**: MySQL server not running  
**Fix**:
```bash
# Windows
net start MySQL80

# macOS
brew services start mysql

# Linux
sudo systemctl start mysql
```

---

### Error: `Access denied for user 'root'@'localhost'`
**Cause**: Wrong password in `DBConnection.java`  
**Fix**: Update `PASSWORD` in `DBConnection.java` to match your MySQL root password

---

### Error: `Unknown database 'student_db'`
**Cause**: SQL schema not imported  
**Fix**: Run `schema.sql` in MySQL (see Step 2)

---

### Error: Port 3306 already in use
**Cause**: Another MySQL or service on port 3306  
**Fix**: Change URL in `DBConnection.java`:
```java
private static final String URL = "jdbc:mysql://localhost:3307/student_db?useSSL=false&serverTimezone=UTC";
```

---

## 📚 Viva Explanation (Short & Simple)

**Q: What is JDBC?**  
A: JDBC (Java Database Connectivity) is a Java API that allows Java programs to connect and execute queries on relational databases like MySQL.

**Q: What is a PreparedStatement and why use it?**  
A: PreparedStatement is a precompiled SQL statement. It prevents SQL injection attacks and improves performance compared to plain Statement.

**Q: What is the DAO pattern?**  
A: DAO (Data Access Object) separates database logic from UI logic. `StudentDAO.java` handles all CRUD operations; `StudentUI.java` just calls these methods.

**Q: What is Swing?**  
A: Java Swing is a GUI toolkit for building desktop windows, forms, tables, and buttons in Java — all written in pure Java, no OS dependency.

**Q: What is `JTable` used for?**  
A: `JTable` displays data in a grid (rows and columns), backed by a `DefaultTableModel` which acts as the data source.

**Q: What is `SwingUtilities.invokeLater()`?**  
A: It ensures the GUI is created on the Event Dispatch Thread (EDT), which is the safe, correct way to build Swing UIs.

---

## 📦 Tech Stack Summary

| Technology       | Purpose                        |
|------------------|-------------------------------|
| Core Java        | Business logic, data model     |
| Java Swing       | Desktop GUI                    |
| MySQL 8+         | Relational database            |
| JDBC             | Java ↔ MySQL connectivity      |
| PreparedStatement| Safe SQL queries               |

---

*Built with ❤️ for learning Java + MySQL CRUD operations.*
