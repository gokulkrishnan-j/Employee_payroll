package com.payroll.dao;

import com.payroll.db.DBConnection;
import com.payroll.model.Payroll;

import java.sql.*;

public class PayrollDAO {

    public void savePayroll(Payroll payroll) throws SQLException {
        String sql = "INSERT INTO payroll(employee_id, month, year, gross_salary, net_salary) " +
                     "VALUES(?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, payroll.getEmployeeId());
            ps.setInt(2, payroll.getMonth());
            ps.setInt(3, payroll.getYear());
            ps.setDouble(4, payroll.getGrossSalary());
            ps.setDouble(5, payroll.getNetSalary());

            ps.executeUpdate();
        }
    }
}
