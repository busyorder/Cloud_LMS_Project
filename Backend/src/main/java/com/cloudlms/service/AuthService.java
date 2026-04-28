package com.cloudlms.service;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.cloudlms.dao.DatabaseConnector;
import com.cloudlms.model.User;

public class AuthService {

    // 🔹 REGISTER USER
    public boolean register(User user) {
        try (Connection con = DatabaseConnector.getConnection()) {

            if (con == null) {
                System.out.println("❌ No DB Connection");
                return false;
            }

            String sql = "INSERT INTO users(name, email, password, role) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getRole());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // 🔹 LOGIN USER
    public User login(String email, String password) {
        try (Connection con = DatabaseConnector.getConnection()) {

            String sql = "SELECT * FROM users WHERE email=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, password);

            var rs = ps.executeQuery();

            if (rs.next()) {
                User u = new User();
                u.setId(rs.getInt("id"));
                u.setName(rs.getString("name"));
                u.setEmail(rs.getString("email"));
                u.setRole(rs.getString("role"));
                return u;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
