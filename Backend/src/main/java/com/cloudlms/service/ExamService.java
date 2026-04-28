package com.cloudlms.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.cloudlms.dao.DatabaseConnector;
import com.cloudlms.model.Exam;

@Service
public class ExamService {

    // ================= GET ALL =================
    public List<Exam> getAllExams() {

        List<Exam> list = new ArrayList<>();
        String sql = "SELECT id, name, date, duration, course_id FROM exams";

        try (Connection con = DatabaseConnector.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Exam e = new Exam();
                e.setId(rs.getLong("id"));
                e.setName(rs.getString("name"));
                e.setDate(rs.getString("date"));
                e.setDuration(rs.getString("duration"));
                e.setCourseId(rs.getLong("course_id"));
                list.add(e);
            }

        } catch (Exception ex) {
            throw new RuntimeException("Failed to fetch exams", ex);
        }

        return list;
    }

    // ================= COUNT =================
    public long countExams() {

        String sql = "SELECT COUNT(*) FROM exams";

        try (Connection con = DatabaseConnector.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getLong(1);
            }

        } catch (Exception ex) {
            throw new RuntimeException("Failed to count exams", ex);
        }

        return 0;
    }

    // ================= SAVE =================
    public int saveExam(Exam exam) {

        if (exam.getCourseId() <= 0) {
            throw new RuntimeException("Invalid courseId");
        }

        String sql = "INSERT INTO exams (name, date, duration, course_id) VALUES (?, ?, ?, ?)";

        try (Connection con = DatabaseConnector.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, exam.getName());
            ps.setString(2, exam.getDate());
            ps.setString(3, exam.getDuration());
            ps.setLong(4, exam.getCourseId());

            int rows = ps.executeUpdate();

            if (rows == 0) {
                throw new RuntimeException("Insert failed, no rows affected.");
            }

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1); // return new exam ID
            }

        } catch (Exception ex) {
            throw new RuntimeException("Failed to save exam", ex);
        }

        return 0;
    }

    // ================= UPDATE =================
    public void updateExam(int id, Exam exam) {

        String sql = "UPDATE exams SET name=?, date=?, duration=?, course_id=? WHERE id=?";

        try (Connection con = DatabaseConnector.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, exam.getName());
            ps.setString(2, exam.getDate());
            ps.setString(3, exam.getDuration());
            ps.setLong(4, exam.getCourseId());
            ps.setInt(5, id);

            int rows = ps.executeUpdate();

            if (rows == 0) {
                throw new RuntimeException("Update failed. Exam not found.");
            }

        } catch (Exception ex) {
            throw new RuntimeException("Failed to update exam", ex);
        }
    }

    // ================= DELETE =================
    public void deleteExam(int id) {

        String sql = "DELETE FROM exams WHERE id=?";

        try (Connection con = DatabaseConnector.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows == 0) {
                throw new RuntimeException("Delete failed. Exam not found.");
            }

        } catch (Exception ex) {
            throw new RuntimeException("Failed to delete exam", ex);
        }
    }
}