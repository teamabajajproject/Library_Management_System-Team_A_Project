# Library Management System

A menu-driven, console-based Library Management System developed using **Java**, **JDBC**, and **MySQL**. The application manages books, students, and book issue/return transactions through a console menu.

## Features

### 1. Book Management
- Add new books.
- Display all books.
- Update book details.
- Delete books.
- Search books by book name, author, or category.

### 2. Student Management
- Add students with name, roll number, course, and mobile number.
- Display all students.
- Update student records.
- Delete student records.
- Search students by name, student ID, or roll number.

### 3. Book Issue and Return Management
- Issue books to registered students.
- Display issue and return records.
- Check book availability before issuing.
- Allow a maximum of **3 active issued books per student**.
- Set the due date to **15 days after the issue date**.
- Calculate a fine of **₹10 per day** for late returns.
- Automatically update book quantity when a book is issued or returned.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java (JDK 21) | Application development |
| JDBC | Database connectivity |
| MySQL | Database management |
| MySQL Connector/J | JDBC driver for MySQL |
| Eclipse IDE | Development environment |

## Project Structure

```text
LibraryManagementSystem/
│
├── src/
│   └── com/
│       └── library/
│           ├── cls/
│           │   └── LibraryManagement.java
│           │
│           ├── colors/
│           │   └── Colors.java
│           │
│           ├── db/
│           │   ├── BookDButils.java
│           │   ├── DBCredentials.java
│           │   ├── IssueDButils.java
│           │   └── StudentDButils.java
│           │
│           └── poj/
│               ├── Book.java
│               ├── IssuedBook.java
│               └── Students.java
│
├── dbms.txt
├── .settings/
├── .classpath
└── .project
```

## Prerequisites

Make sure you have installed the following software:

- Java JDK 21 or later.
- MySQL Server 8.0 or later.
- MySQL Workbench (optional).
- MySQL Connector/J.
- Eclipse IDE.

## Database Setup

The application uses a MySQL database named **`library`**.

The project includes a `dbms.txt` file containing the SQL script to create the database and its tables.

### Database Tables

The database contains the following three tables:

**1. books**

Stores information about books available in the library.

| Column Name | Data Type | Description |
|---|---|---|
| bookid | INT | Primary Key, Auto Increment |
| bookname | VARCHAR(100) | Book Name |
| author | VARCHAR(100) | Author Name |
| category | VARCHAR(50) | Book Category |
| price | DECIMAL(10,2) | Book Price |
| quantity | INT | Available Quantity |

**2. students**

Stores registered student information.

| Column Name | Data Type | Description |
|---|---|---|
| student_id | INT | Primary Key, Auto Increment |
| name | VARCHAR(100) | Student Name |
| roll_number | VARCHAR(50) | Roll Number |
| course | VARCHAR(50) | Course Name |
| mobile_number | VARCHAR(15) | Mobile Number |

**3. issudetails**

Stores book issue and return transaction details.

| Column Name | Data Type | Description |
|---|---|---|
| issue_id | INT | Primary Key, Auto Increment |
| student_id | INT | Student ID |
| book_id | INT | Book ID |
| issue_date | DATE | Book Issue Date |
| due_date | DATE | Book Due Date |
| return_date | DATE | Book Return Date |
| fine | DOUBLE | Late Return Fine |
| status | VARCHAR(20) | Issue Status |

### Create Database and Tables

1. Start your MySQL Server.
2. Open MySQL Workbench.
3. Open the `dbms.txt` file available in the project folder.
4. Execute the complete SQL script.
5. Refresh the Schemas panel.
6. Verify that the `library` database and all three tables are created successfully.

Alternatively, execute the following command from the project directory:

```bash
mysql -u root -p < dbms.txt
```

Enter your MySQL password when prompted.

## Database Configuration

Open the following Java file:

```text
src/com/library/db/DBCredentials.java
```

Configure your MySQL database connection details:

```java
String url = "jdbc:mysql://localhost:3306/library";
String username = "root";
String password = "YOUR_MYSQL_PASSWORD";
```

**Important:** Update the username and password according to your local MySQL configuration.

Do not upload your actual database credentials to a public GitHub repository.

## MySQL Connector/J Configuration

To connect Java with MySQL, you need MySQL Connector/J.

1. Download MySQL Connector/J from the official website:

   https://dev.mysql.com/downloads/connector/j/

2. Open Eclipse IDE.
3. Right-click your project.
4. Select **Build Path → Configure Build Path**.
5. Open the **Libraries** tab.
6. Select **Classpath → Add External JARs**.
7. Choose the downloaded MySQL Connector/J JAR file.
8. Click **Apply and Close**.

## Import and Run the Project in Eclipse

Follow these steps to run the application:

1. Clone or download the project from GitHub.
2. Open Eclipse IDE.
3. Navigate to **File → Import**.
4. Select **General → Existing Projects into Workspace**.
5. Browse and select the `LibraryManagementSystem` project folder.
6. Click **Finish**.
7. Configure MySQL Connector/J in the Java Build Path.
8. Execute the `dbms.txt` SQL script in MySQL.
9. Update MySQL credentials in `DBCredentials.java`.
10. Open `LibraryManagement.java`.
11. Right-click and select **Run As → Java Application**.

## Application Menu

The application provides a menu-driven console interface with the following main options:

```text
========================================
       LIBRARY MANAGEMENT SYSTEM
========================================

1. Book Management
2. Borrower Portal
3. Issue & Return Management
4. Exit

========================================
```

Select the desired option and follow the console instructions to perform the required operations.

## Contributors

This project was collaboratively developed by:

1. **Ujjwal Maurya**
2. **Sonu Katiyar**
3. **Tushar Chaudhari**
4. **Pranav Gadakh**

## Key Highlights

- Console-based Java application.
- Object-Oriented Programming principles.
- JDBC connectivity with MySQL.
- CRUD operations for books and students.
- Book issue and return management.
- Automatic fine calculation for late returns.
- Modular package structure for better code organization.

## Future Enhancements

- Add a graphical user interface using Java Swing or JavaFX.
- Implement student login and authentication.
- Generate library transaction reports.
- Add book reservation functionality.

---

**Developed with Java, JDBC, and MySQL.**
