package com.payroll.dao;

import com.payroll.db.DBConnection;
import com.payroll.model.Employee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    public void addEmployee(Employee emp) throws SQLException {
        String sql = "INSERT INTO employees(name, email, phone, location, role_id, experience_level, " +
                     "basic_salary, hra, da, deductions) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, emp.getName());
            ps.setString(2, emp.getEmail());
            ps.setString(3, emp.getPhone());
            ps.setString(4, emp.getLocation());
            ps.setInt(5, emp.getRoleId());
            ps.setString(6, emp.getExperienceLevel());
            ps.setDouble(7, emp.getBasicSalary());
            ps.setDouble(8, emp.getHra());
            ps.setDouble(9, emp.getDa());
            ps.setDouble(10, emp.getDeductions());

            ps.executeUpdate();
        }
    }

    public void updateEmployee(Employee emp) throws SQLException {
        String sql = "UPDATE employees SET name=?, email=?, phone=?, location=?, role_id=?, experience_level=?, " +
                     "basic_salary=?, hra=?, da=?, deductions=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, emp.getName());
            ps.setString(2, emp.getEmail());
            ps.setString(3, emp.getPhone());
            ps.setString(4, emp.getLocation());
            ps.setInt(5, emp.getRoleId());
            ps.setString(6, emp.getExperienceLevel());
            ps.setDouble(7, emp.getBasicSalary());
            ps.setDouble(8, emp.getHra());
            ps.setDouble(9, emp.getDa());
            ps.setDouble(10, emp.getDeductions());
            ps.setInt(11, emp.getId());

            ps.executeUpdate();
        }
    }

    public void deleteEmployee(int id) throws SQLException {
        String sql = "DELETE FROM employees WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public Employee getEmployeeById(int id) throws SQLException {
        String sql = "SELECT * FROM employees WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Employee emp = new Employee();
                    emp.setId(rs.getInt("id"));
                    emp.setName(rs.getString("name"));
                    emp.setEmail(rs.getString("email"));
                    emp.setPhone(rs.getString("phone"));
                    emp.setLocation(rs.getString("location"));
                    emp.setRoleId(rs.getInt("role_id"));
                    emp.setExperienceLevel(rs.getString("experience_level"));
                    emp.setBasicSalary(rs.getDouble("basic_salary"));
                    emp.setHra(rs.getDouble("hra"));
                    emp.setDa(rs.getDouble("da"));
                    emp.setDeductions(rs.getDouble("deductions"));
                    return emp;
                }
            }
        }
        return null;
    }

    public List<Employee> getAllEmployees() throws SQLException {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM employees";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Employee emp = new Employee();
                emp.setId(rs.getInt("id"));
                emp.setName(rs.getString("name"));
                emp.setEmail(rs.getString("email"));
                emp.setPhone(rs.getString("phone"));
                emp.setLocation(rs.getString("location"));
                emp.setRoleId(rs.getInt("role_id"));
                emp.setExperienceLevel(rs.getString("experience_level"));
                emp.setBasicSalary(rs.getDouble("basic_salary"));
                emp.setHra(rs.getDouble("hra"));
                emp.setDa(rs.getDouble("da"));
                emp.setDeductions(rs.getDouble("deductions"));
                list.add(emp);
            }
        }
        return list;
    }
}
