# Employee Payroll System (Java 21 + JDBC + Gmail + HTML/CSS/JS)

## Features
- HR can add / update / delete employees
- Role-based salary selection with validation
- Validates Gmail, phone, and location before saving employee
- Generates payslip for a given month/year
- Sends payslip to employee via Gmail (using app password)
- MySQL as database
- Simple frontend using HTML, CSS, and JavaScript (static UI description)

## How to run

1. Import this Maven project into Eclipse (File -> Import -> Existing Maven Projects).
2. Run the SQL script from `sql/schema.sql` in MySQL to create the database and tables.
3. Edit `DBConnection.java` if your MySQL user/password are different (currently root/root).
4. Edit `EmailService.java` and put your real Gmail + App Password.
5. Run `Main.java` as a Java Application.
