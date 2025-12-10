# Employee Payroll Management System  
### Java 21 • JDBC • MySQL • Maven • Gmail SMTP • HTML/CSS/JS Frontend

A complete HR-driven payroll management system where the HR team can:

- Add employees with role-based salary validation  
- Update and delete employee records  
- Validate Gmail, phone number, and location before insertion  
- Generate monthly payslips  
- Email payslips automatically using Gmail SMTP (Jakarta Mail)  
- Store payroll history in MySQL  
- Use a clean HTML/CSS/JS frontend UI mockup  

---

## 🚀 Tech Stack

### **Backend**
- Java 21  
- JDBC  
- Maven  
- MySQL 8+  
- Jakarta Mail (Gmail SMTP)

### **Frontend**
- HTML  
- CSS  
- JavaScript  

### **Database**
- MySQL (`payroll_db`)

---

## 📂 Project Structure

```
employee-payroll-system/
├── pom.xml
├── README.md
├── sql/
│   └── schema.sql
├── src/
│   └── main/java/com/payroll/
│       ├── Main.java
│       ├── db/
│       │   └── DBConnection.java
│       ├── model/
│       │   ├── Employee.java
│       │   ├── Role.java
│       │   ├── Payroll.java
│       │   └── Payslip.java
│       ├── dao/
│       │   ├── EmployeeDAO.java
│       │   ├── RoleDAO.java
│       │   └── PayrollDAO.java
│       ├── service/
│       │   ├── PayrollService.java
│       │   └── PayslipFormatter.java
│       └── email/
│           └── EmailService.java
└── frontend/
    ├── index.html
    ├── style.css
    └── app.js
```

---

## 🛠️ Prerequisites

Before running the project, make sure you have:

- JDK 21 installed  
- Eclipse / IntelliJ / VS Code (any Java IDE)
- MySQL Server installed and running
- Maven installed (or use IDE auto-import)
- A Gmail account with **App Password enabled**

---

## 🧩 🔐 Gmail App Password Setup (Required for Email Sending)

Gmail **will NOT** allow normal password login from Java.  
You MUST create an App Password.

1. Enable **2-Step Verification**  
   https://myaccount.google.com/security

2. Go to **App Passwords**  
   https://myaccount.google.com/apppasswords

3. Select:
   - App → *Mail*  
   - Device → *Other* → "PayrollApp"

4. Copy the 16-character password (no spaces)

Put it here:

```java
private final String username = "yourgmail@gmail.com";
private final String appPassword = "your_app_password_here"; 
```

---

## 🗄️ Database Setup

Run the SQL script:

```
sql/schema.sql
```

This will:

- Create database: `payroll_db`
- Create tables:
  - `roles`
  - `employees`
  - `payroll`
- Insert 14 job roles with salary bands for JUNIOR and EXPERIENCED levels

---

## 🔌 Configure MySQL Connection

In `DBConnection.java`:

```java
private static final String URL = "jdbc:mysql://localhost:3306/payroll_db";
private static final String USER = "root";
private static final String PASSWORD = "root";
```

Modify only if your DB username/password differs.

---

## ▶️ Running the Application

### 📌 Backend (Console Application)

Open `Main.java`

Run → **Java Application**

You will see:

```
=== Employee Payroll System (HR) ===
1. Add Employee
2. Update Employee
3. Delete Employee
4. View All Employees
5. Generate Payslip & Send Email
6. Exit
```

---

## 🧮 Salary Rules (Role-Based Validation)

Each role has:

- JUNIOR: min–max LPA  
- EXPERIENCED: min–max LPA  

Example:

| Role | Junior LPA | Exp LPA |
|------|------------|----------|
| Backend Developer | 6–8 | 15–20 |

During employee creation, the system ensures:

- Salary is inside allowed range  
- Gmail must end with `@gmail.com`  
- Phone number must be 10 digits  
- Location must be at least 3 characters  

---

## ✉️ Payslip Generation + Emailing

When HR chooses **Generate Payslip**, the system:

1. Retrieves employee data  
2. Calculates:

```
gross = basic + HRA + DA
net   = gross - deductions
```

3. Stores payroll record in DB  
4. Prepares formatted payslip text  
5. Sends email via Gmail SMTP  

---

## 🌐 Frontend UI (Static Mockup)

Not connected to backend — just UI preview.

Located in:

```
frontend/index.html
```

Can be opened in any browser.

---

## 📦 How to Import Project in Eclipse

1. Extract ZIP folder  
2. Open Eclipse  
3. File → Import  
4. Maven → Existing Maven Project  
5. Select extracted folder  
6. Finish  
7. Right-click project → Maven → Update Project  

---

## 🔧 Build & Run with Maven (CLI Option)

```
mvn clean install
mvn exec:java -Dexec.mainClass="com.payroll.Main"
```

---

## 🤝 Contribution Guide

Pull requests welcome.  
Before contributing:

- Follow MVC structure  
- Test database changes  
- Validate user input  
- Never commit real passwords  

---

## 📜 License

This project is provided for educational and personal development use.
