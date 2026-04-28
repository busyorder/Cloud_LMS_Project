package com.cloudlms.controller;

import com.cloudlms.dao.DatabaseConnector;
import com.cloudlms.model.User;
import org.springframework.web.bind.annotation.*;

import java.sql.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @PostMapping("/register")
    public String register(@RequestBody User u) {

        try (Connection con = DatabaseConnector.getConnection()) {

            String sql = "INSERT INTO users(name,email,password,role) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, u.getName());
            ps.setString(2, u.getEmail());
            ps.setString(3, u.getPassword());
            ps.setString(4, u.getRole());

            ps.executeUpdate();
            return "User Registered Successfully";

        } catch (Exception e) {
            e.printStackTrace();
            return "Registration Failed";
        }
    }
}
