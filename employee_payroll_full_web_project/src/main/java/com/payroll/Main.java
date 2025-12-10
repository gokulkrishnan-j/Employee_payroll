package com.payroll;

import com.payroll.dao.EmployeeDAO;
import com.payroll.dao.RoleDAO;
import com.payroll.email.EmailService;
import com.payroll.model.Employee;
import com.payroll.model.Role;
import com.payroll.model.Payslip;
import com.payroll.service.PayrollService;
import com.payroll.service.PayslipFormatter;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        EmployeeDAO employeeDAO = new EmployeeDAO();
        PayrollService payrollService = new PayrollService();
        EmailService emailService = new EmailService();

        while (true) {
            System.out.println("\n=== Employee Payroll System (HR) ===");
            System.out.println("1. Add Employee");
            System.out.println("2. Update Employee");
            System.out.println("3. Delete Employee");
            System.out.println("4. View All Employees");
            System.out.println("5. Generate Payslip & Send Email");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            try {
                switch (choice) {
                    case 1 -> addEmployee(employeeDAO);
                    case 2 -> updateEmployee(employeeDAO);
                    case 3 -> deleteEmployee(employeeDAO);
                    case 4 -> viewAllEmployees(employeeDAO);
                    case 5 -> generatePayslipAndSend(employeeDAO, payrollService, emailService);
                    case 6 -> {
                        System.out.println("Exiting...");
                        System.exit(0);
                    }
                    default -> System.out.println("Invalid choice. Try again.");
                }
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static boolean isValidGmail(String email) {
        return email != null &&
                email.matches("^[A-Za-z0-9+_.-]+@gmail\\.com$");
    }

    private static boolean isValidPhone(String phone) {
        return phone != null && phone.matches("\\d{10}");
    }

    private static boolean isValidLocation(String location) {
        return location != null && !location.isBlank() && location.length() >= 3;
    }

    private static void addEmployee(EmployeeDAO empDao) throws Exception {

        RoleDAO roleDao = new RoleDAO();

        List<Role> roles = roleDao.getAllRoles();
        if (roles.isEmpty()) {
            System.out.println("No roles configured. Run SQL script to insert roles.");
            return;
        }

        System.out.println("\nAvailable Roles:");
        System.out.println("ID | Role Name | Junior (LPA) | Experienced (LPA)");
        for (Role r : roles) {
            System.out.printf("%d | %s | %.1f–%.1f | %.1f–%.1f%n",
                    r.getId(), r.getName(),
                    r.getJuniorMin(), r.getJuniorMax(),
                    r.getExperiencedMin(), r.getExperiencedMax());
        }

        System.out.print("\nName: ");
        String name = sc.nextLine();

        String email;
        while (true) {
            System.out.print("Gmail (only @gmail.com): ");
            email = sc.nextLine();
            if (isValidGmail(email)) break;
            System.out.println("Invalid Gmail. Example: example@gmail.com");
        }

        String phone;
        while (true) {
            System.out.print("Phone (10 digits): ");
            phone = sc.nextLine();
            if (isValidPhone(phone)) break;
            System.out.println("Invalid phone. Only 10 digits allowed.");
        }

        String location;
        while (true) {
            System.out.print("Location (city / area): ");
            location = sc.nextLine();
            if (isValidLocation(location)) break;
            System.out.println("Invalid location. Enter at least 3 characters.");
        }

        System.out.print("Enter Role ID from the above list: ");
        int roleId = Integer.parseInt(sc.nextLine());
        Role chosenRole = roleDao.getRoleById(roleId);
        if (chosenRole == null) {
            System.out.println("Invalid Role ID.");
            return;
        }

        String experienceLevel;
        while (true) {
            System.out.print("Experience Level (JUNIOR / EXPERIENCED): ");
            experienceLevel = sc.nextLine().trim().toUpperCase();
            if (experienceLevel.equals("JUNIOR") || experienceLevel.equals("EXPERIENCED")) break;
            System.out.println("Enter JUNIOR or EXPERIENCED.");
        }

        double basic;
        while (true) {
            System.out.print("Basic Salary (LPA) for this role: ");
            basic = Double.parseDouble(sc.nextLine());

            if (experienceLevel.equals("JUNIOR")) {
                if (basic >= chosenRole.getJuniorMin() && basic <= chosenRole.getJuniorMax()) break;
                System.out.printf("Basic salary must be between %.1f and %.1f LPA for JUNIOR %s%n",
                        chosenRole.getJuniorMin(), chosenRole.getJuniorMax(), chosenRole.getName());
            } else {
                if (basic >= chosenRole.getExperiencedMin() && basic <= chosenRole.getExperiencedMax()) break;
                System.out.printf("Basic salary must be between %.1f and %.1f LPA for EXPERIENCED %s%n",
                        chosenRole.getExperiencedMin(), chosenRole.getExperiencedMax(), chosenRole.getName());
            }
        }

        System.out.print("HRA: ");
        double hra = Double.parseDouble(sc.nextLine());
        System.out.print("DA: ");
        double da = Double.parseDouble(sc.nextLine());
        System.out.print("Deductions: ");
        double ded = Double.parseDouble(sc.nextLine());

        Employee emp = new Employee();
        emp.setName(name);
        emp.setEmail(email);
        emp.setPhone(phone);
        emp.setLocation(location);
        emp.setRoleId(roleId);
        emp.setExperienceLevel(experienceLevel);
        emp.setBasicSalary(basic);
        emp.setHra(hra);
        emp.setDa(da);
        emp.setDeductions(ded);

        empDao.addEmployee(emp);
        System.out.println("Employee added successfully with validated details and role-based salary.");
    }

    private static void updateEmployee(EmployeeDAO dao) throws SQLException {
        System.out.print("Enter Employee ID to update: ");
        int id = Integer.parseInt(sc.nextLine());

        Employee emp = dao.getEmployeeById(id);
        if (emp == null) {
            System.out.println("Employee not found.");
            return;
        }

        System.out.print("New Name (" + emp.getName() + "): ");
        String name = sc.nextLine();
        if (!name.isBlank()) emp.setName(name);

        System.out.print("New Email (" + emp.getEmail() + "): ");
        String email = sc.nextLine();
        if (!email.isBlank()) {
            if (!isValidGmail(email)) {
                System.out.println("Invalid Gmail. Update cancelled.");
                return;
            }
            emp.setEmail(email);
        }

        System.out.print("New Phone (" + emp.getPhone() + "): ");
        String phone = sc.nextLine();
        if (!phone.isBlank()) {
            if (!isValidPhone(phone)) {
                System.out.println("Invalid phone. Update cancelled.");
                return;
            }
            emp.setPhone(phone);
        }

        System.out.print("New Location (" + emp.getLocation() + "): ");
        String location = sc.nextLine();
        if (!location.isBlank()) {
            if (!isValidLocation(location)) {
                System.out.println("Invalid location. Update cancelled.");
                return;
            }
            emp.setLocation(location);
        }

        System.out.print("New Basic Salary (" + emp.getBasicSalary() + "): ");
        String basicStr = sc.nextLine();
        if (!basicStr.isBlank()) emp.setBasicSalary(Double.parseDouble(basicStr));

        System.out.print("New HRA (" + emp.getHra() + "): ");
        String hraStr = sc.nextLine();
        if (!hraStr.isBlank()) emp.setHra(Double.parseDouble(hraStr));

        System.out.print("New DA (" + emp.getDa() + "): ");
        String daStr = sc.nextLine();
        if (!daStr.isBlank()) emp.setDa(Double.parseDouble(daStr));

        System.out.print("New Deductions (" + emp.getDeductions() + "): ");
        String dedStr = sc.nextLine();
        if (!dedStr.isBlank()) emp.setDeductions(Double.parseDouble(dedStr));

        dao.updateEmployee(emp);
        System.out.println("Employee updated successfully.");
    }

    private static void deleteEmployee(EmployeeDAO dao) throws SQLException {
        System.out.print("Enter Employee ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());
        dao.deleteEmployee(id);
        System.out.println("Employee deleted successfully.");
    }

    private static void viewAllEmployees(EmployeeDAO dao) throws SQLException {
        List<Employee> employees = dao.getAllEmployees();
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        System.out.println("\nID | Name | Email | Phone | Location | RoleId | Level | Basic | HRA | DA | Ded");
        for (Employee e : employees) {
            System.out.println(e.getId() + " | " + e.getName() + " | " + e.getEmail() +
                    " | " + e.getPhone() + " | " + e.getLocation() +
                    " | " + e.getRoleId() + " | " + e.getExperienceLevel() +
                    " | " + e.getBasicSalary() +
                    " | " + e.getHra() + " | " + e.getDa() + " | " + e.getDeductions());
        }
    }

    private static void generatePayslipAndSend(EmployeeDAO empDao,
                                               PayrollService payrollService,
                                               EmailService emailService) throws Exception {
        System.out.print("Enter Employee ID: ");
        int id = Integer.parseInt(sc.nextLine());

        Employee emp = empDao.getEmployeeById(id);
        if (emp == null) {
            System.out.println("Employee not found.");
            return;
        }

        System.out.print("Month (1-12): ");
        int month = Integer.parseInt(sc.nextLine());
        System.out.print("Year (e.g., 2025): ");
        int year = Integer.parseInt(sc.nextLine());

        Payslip payslip = payrollService.generatePayslip(emp, month, year);

        PayslipFormatter formatter = new PayslipFormatter();
        String slipText = formatter.format(payslip);

        System.out.println("\n===== GENERATED PAYSLIP =====\n");
        System.out.println(slipText);

        System.out.print("Send payslip to " + emp.getEmail() + " ? (y/n): ");
        String opt = sc.nextLine();
        if (opt.equalsIgnoreCase("y")) {
            emailService.sendPayslip(emp.getEmail(),
                    "Payslip - " + month + "/" + year,
                    slipText);
            System.out.println("Payslip emailed successfully.");
        } else {
            System.out.println("Email cancelled.");
        }
    }
}
