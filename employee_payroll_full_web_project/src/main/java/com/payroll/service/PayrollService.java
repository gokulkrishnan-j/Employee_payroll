package com.payroll.service;

import com.payroll.dao.PayrollDAO;
import com.payroll.model.Employee;
import com.payroll.model.Payroll;
import com.payroll.model.Payslip;

import java.sql.SQLException;
import java.time.YearMonth;

public class PayrollService {

    private final PayrollDAO payrollDAO;

    public PayrollService() {
        this.payrollDAO = new PayrollDAO();
    }

    public Payslip generatePayslip(Employee emp, int month, int year) throws SQLException {
        double gross = emp.getBasicSalary() + emp.getHra() + emp.getDa();
        double net = gross - emp.getDeductions();

        Payroll payroll = new Payroll(emp.getId(), month, year, gross, net);
        payrollDAO.savePayroll(payroll);

        return new Payslip(
                emp,
                YearMonth.of(year, month),
                emp.getBasicSalary(),
                emp.getHra(),
                emp.getDa(),
                emp.getDeductions(),
                gross,
                net
        );
    }
}
