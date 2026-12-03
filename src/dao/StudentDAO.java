package dao;

import db.DBConnection;
import model.Student;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** All database work related to the students table (CRUD + search). */
public class StudentDAO {

    // CREATE
    public boolean addStudent(Student s) throws SQLException {
        String sql = "INSERT INTO students (name, email, course, phone, enrollment_date) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getCourse());
            ps.setString(4, s.getPhone());
            ps.setDate(5, Date.valueOf(s.getEnrollmentDate()));
            return ps.executeUpdate() > 0;
        }
    }

    // READ (all students)
    public List<Student> getAllStudents() throws SQLException {
        String sql = "SELECT * FROM students ORDER BY student_id";
        List<Student> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(makeStudent(rs));
            }
        }
        return list;
    }

    // UPDATE
    public boolean updateStudent(Student s) throws SQLException {
        String sql = "UPDATE students SET name=?, email=?, course=?, phone=?, enrollment_date=? WHERE student_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getCourse());
            ps.setString(4, s.getPhone());
            ps.setDate(5, Date.valueOf(s.getEnrollmentDate()));
            ps.setInt(6, s.getStudentId());
            return ps.executeUpdate() > 0;
        }
    }

    // DELETE
    public boolean deleteStudent(int studentId) throws SQLException {
        String sql = "DELETE FROM students WHERE student_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            return ps.executeUpdate() > 0;
        }
    }

    // SEARCH by "Student ID", "Name" or "Course"
    public List<Student> searchStudents(String searchBy, String keyword) throws SQLException {
        List<Student> list = new ArrayList<>();
        String sql;
        if (searchBy.equals("Student ID")) {
            sql = "SELECT * FROM students WHERE student_id = ?";
        } else if (searchBy.equals("Name")) {
            sql = "SELECT * FROM students WHERE name LIKE ?";
        } else {
            sql = "SELECT * FROM students WHERE course LIKE ?";
        }

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            if (searchBy.equals("Student ID")) {
                ps.setInt(1, Integer.parseInt(keyword.trim()));
            } else {
                ps.setString(1, "%" + keyword.trim() + "%");
            }
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(makeStudent(rs));
            }
        }
        return list;
    }

    // helper: turns one row of the result into a Student object
    private Student makeStudent(ResultSet rs) throws SQLException {
        Student s = new Student();
        s.setStudentId(rs.getInt("student_id"));
        s.setName(rs.getString("name"));
        s.setEmail(rs.getString("email"));
        s.setCourse(rs.getString("course"));
        s.setPhone(rs.getString("phone"));
        s.setEnrollmentDate(rs.getDate("enrollment_date").toString());
        return s;
    }
}
