package com.payroll.service;

import com.payroll.model.Payslip;
import com.payroll.model.Employee;

public class PayslipFormatter {

    public String format(Payslip ps) {

        Employee emp = ps.getEmployee();
        StringBuilder sb = new StringBuilder();

        sb.append("================================================\n");
        sb.append("                  PAYSLIP                       \n");
        sb.append("================================================\n");
        sb.append("Company      : XYZ Software Pvt. Ltd\n");
        sb.append("Month        : ").append(ps.getSalaryMonth()).append("\n\n");

        sb.append("Employee Details\n");
        sb.append("---------------------------------------------\n");
        sb.append("ID           : ").append(emp.getId()).append("\n");
        sb.append("Name         : ").append(emp.getName()).append("\n");
        sb.append("Email        : ").append(emp.getEmail()).append("\n");
        sb.append("Location     : ").append(emp.getLocation()).append("\n\n");

        sb.append("Salary Breakdown\n");
        sb.append("---------------------------------------------\n");
        sb.append("Basic Salary : ").append(ps.getBasicSalary()).append("\n");
        sb.append("HRA          : ").append(ps.getHra()).append("\n");
        sb.append("DA           : ").append(ps.getDa()).append("\n");
        sb.append("Deductions   : ").append(ps.getDeductions()).append("\n\n");

        sb.append("---------------------------------------------\n");
        sb.append("Gross Salary : ").append(ps.getGrossSalary()).append("\n");
        sb.append("Net Salary   : ").append(ps.getNetSalary()).append("\n");
        sb.append("---------------------------------------------\n\n");
        sb.append("This is an auto-generated payslip.\n");

        return sb.toString();
    }
}
