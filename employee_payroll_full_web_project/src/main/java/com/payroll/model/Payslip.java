package com.payroll.model;

import java.time.YearMonth;

public class Payslip {

    private Employee employee;
    private YearMonth salaryMonth;

    private double basicSalary;
    private double hra;
    private double da;
    private double deductions;

    private double grossSalary;
    private double netSalary;

    public Payslip(Employee employee, YearMonth salaryMonth,
                   double basicSalary, double hra, double da, double deductions,
                   double grossSalary, double netSalary) {

        this.employee = employee;
        this.salaryMonth = salaryMonth;

        this.basicSalary = basicSalary;
        this.hra = hra;
        this.da = da;
        this.deductions = deductions;

        this.grossSalary = grossSalary;
        this.netSalary = netSalary;
    }

    public Employee getEmployee() {
        return employee;
    }
    public YearMonth getSalaryMonth() {
        return salaryMonth;
    }

    public double getBasicSalary() {
        return basicSalary;
    }
    public double getHra() {
        return hra;
    }
    public double getDa() {
        return da;
    }
    public double getDeductions() {
        return deductions;
    }
    public double getGrossSalary() {
        return grossSalary;
    }
    public double getNetSalary() {
        return netSalary;
    }
}
