# \# Employee Payroll Management System

# 

# A console-based Employee Payroll Management System developed using Core Java, JDBC, and MySQL. The application allows administrators to manage employee records, calculate salaries, and maintain payroll information efficiently.

# 

# \---

# 

# \## Features

# 

# \- Add Employee Records

# \- Update Employee Information

# \- Delete Employee Records

# \- View Employee Details

# \- Payroll Calculation

# \- Full-Time Employee Management

# \- Part-Time Employee Management

# \- MySQL Database Integration

# \- JDBC Connectivity

# \- DAO Design Pattern

# \- Exception Handling and Input Validation

# 

# \---

# 

# \## Technologies Used

# 

# \- Java

# \- JDBC

# \- MySQL

# \- Object-Oriented Programming (OOP)

# \- DAO Pattern

# \- SQL

# 

# \---

# 

# \## Project Structure

# 

# ```text

# Employee Payroll System

# │

# ├── Main.java

# ├── Employee.java

# ├── FullTimeEmployee.java

# ├── PartTimeEmployee.java

# ├── EmployeeDAO.java

# ├── DatabaseConnection.java

# ├── setup.sql

# └── screenshots/

# ```

## \# Salary \& Tax Logic

### Full-time Employee

* **Gross Salary** = Fixed monthly salary entered by user
* **Tax Slab**:

|Salary Range|Tax Rate|
|-|-|
|Up to ₹20,000|0%|
|₹20,001 – ₹50,000|5%|
|₹50,001 – ₹1,00,000|10%|
|Above ₹1,00,000|20%|

### Part-time Employee

* **Gross Salary** = Hourly Rate × Hours Worked
* **Tax Rate** = Flat 10% on gross salary

### Net Salary (both types)

* **Net Salary** = Gross Salary − Tax



# \---

## &#x20;#Step-by-Step Setup Instructions



### Step 1 — Install Prerequisites

* Install **JDK 17** or newer: https://adoptium.net
* Install **MySQL 8.x**: https://dev.mysql.com/downloads/
* Download **MySQL Connector/J**: https://dev.mysql.com/downloads/connector/j/

  * Choose "Platform Independent" → download the ZIP → extract `mysql-connector-j-8.x.xx.jar`

### Step 2 — Set Up the Database

Open MySQL Workbench or MySQL CLI and run:

```sql
source /path/to/PayrollSystem/setup.sql
```

Or paste the contents of `setup.sql` directly.

### Step 3 — Edit Database Credentials

Open `src/DatabaseConnection.java` and update:

```java
private static final String USERNAME = "root";     // your MySQL username
private static final String PASSWORD = "your\\\\\\\_password"; // your MySQL password
```

### Step 4 — Compile the Project

Open a terminal in the `src/` folder:

**Windows:**

```cmd
javac -cp .;C:\\\\\\\\path\\\\\\\\to\\\\\\\\mysql-connector-j-8.x.xx.jar \\\\\\\*.java
```

**Linux / macOS:**

```bash
javac -cp .:mysql-connector-j-8.x.xx.jar \\\\\\\*.java
```

### Step 5 — Run the Application

**Windows:**

```cmd
java -cp .;C:\\\\\\\\path\\\\\\\\to\\\\\\\\mysql-connector-j-8.x.xx.jar Main
```

**Linux / macOS:**

```bash
java -cp .:mysql-connector-j-8.x.xx.jar Main
```

\---. Sample Console Output

```
  ╔══════════════════════════════════════════════╗
  ║       EMPLOYEE PAYROLL MANAGEMENT SYSTEM     ║
  ║          Core Java + MySQL (JDBC)            ║
  ╚══════════════════════════════════════════════╝

  ┌─────────────────────────────┐
  │         MAIN MENU           │
  ├─────────────────────────────┤
  │  1. Add Employee            │
  │  2. View All Employees      │
  │  3. Search Employee         │
  │  4. Update Employee         │
  │  5. Delete Employee         │
  │  6. Total Payroll           │
  │  7. Exit                    │
  └─────────────────────────────┘
  Enter your choice: 1

  ── ADD NEW EMPLOYEE ─────────────────────────
  Employee Type:
    1. Full-time (fixed monthly salary)
    2. Part-time (hourly rate × hours worked)
  Select type (1 or 2): 1
  Enter employee name: Alice Johnson
  Enter monthly salary (₹): 60000

  Gross Salary         : ₹ 60000.00
  Tax Deduction        : ₹ 6000.00
  Net Salary           : ₹ 54000.00

  ✔  Employee added successfully!
```

\---



# \## OOP Concepts Implemented

# 

# \### Abstraction

# Implemented using the abstract Employee class.

# 

# \### Inheritance

# FullTimeEmployee and PartTimeEmployee extend Employee.

# 

# \### Polymorphism

# Salary calculation methods are overridden based on employee type.

# 

# \### Encapsulation

# Employee attributes are accessed through getters and setters.

# 

# 

# \## Screenshots

# 

# \### Main Menu

# 

# !\[Main Menu](screenshots/menu.png)

# 

# \### Add Employee

# 

# !\[Add Employee](screenshots/add-employee.png)

# 

# \### View Employee

# 

# !\[View Employee](screenshots/view-employee.png)

# 

# \### Payroll Calculation

# 

# !\[Payroll](screenshots/payroll.png)

# 

# \---

# 

# \## Learning Outcomes

# 

# \- Core Java Programming

# \- JDBC Connectivity

# \- Database Management

# \- OOP Principles

# \- DAO Design Pattern

# \- CRUD Operations

# \- Problem Solving

# 

# \---

# 

# \## Author

# 

# \*\*Punit Jangir\*\*

# 

# BCA (Cyber Security Specialization)  

# SGT University

# 

