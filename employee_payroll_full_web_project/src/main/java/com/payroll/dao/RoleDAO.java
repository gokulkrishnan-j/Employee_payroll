package com.payroll.dao;

import com.payroll.db.DBConnection;
import com.payroll.model.Role;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RoleDAO {

    public List<Role> getAllRoles() throws SQLException {
        List<Role> roles = new ArrayList<>();

        String sql = "SELECT * FROM roles ORDER BY name";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Role r = new Role();
                r.setId(rs.getInt("id"));
                r.setName(rs.getString("name"));
                r.setJuniorMin(rs.getDouble("junior_min"));
                r.setJuniorMax(rs.getDouble("junior_max"));
                r.setExperiencedMin(rs.getDouble("experienced_min"));
                r.setExperiencedMax(rs.getDouble("experienced_max"));
                roles.add(r);
            }
        }
        return roles;
    }

    public Role getRoleById(int id) throws SQLException {
        String sql = "SELECT * FROM roles WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Role r = new Role();
                    r.setId(rs.getInt("id"));
                    r.setName(rs.getString("name"));
                    r.setJuniorMin(rs.getDouble("junior_min"));
                    r.setJuniorMax(rs.getDouble("junior_max"));
                    r.setExperiencedMin(rs.getDouble("experienced_min"));
                    r.setExperiencedMax(rs.getDouble("experienced_max"));
                    return r;
                }
            }
        }
        return null;
    }
}
