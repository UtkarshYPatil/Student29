package com.student.dao;

import com.student.db.DBConnection;
import com.student.model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// every SQL statement for the student table is here
public class StudentDAO {

    public boolean rollExists(String rollNo) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT 1 FROM student WHERE roll_no = ?")) {
            ps.setString(1, rollNo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public void add(String rollNo, String name, String course, String city) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("INSERT INTO student (roll_no, name, course, city) VALUES (?, ?, ?, ?)")) {
            ps.setString(1, rollNo);
            ps.setString(2, name);
            ps.setString(3, course);
            ps.setString(4, city);
            ps.executeUpdate();
        }
    }

    public List<Student> findAll() throws SQLException {
        List<Student> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM student ORDER BY id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(toStudent(rs));
        }
        return list;
    }

    // searches by id if the text is a number, and by roll number in every case
    public Student find(String idOrRoll) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM student WHERE id = ? OR roll_no = ?")) {
            ps.setInt(1, idOrRoll.matches("\\d+") ? Integer.parseInt(idOrRoll) : -1);
            ps.setString(2, idOrRoll);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? toStudent(rs) : null;
            }
        }
    }

    // returns the number of rows changed: 0 means the student was not found
    public int updateCourseCity(int id, String course, String city) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("UPDATE student SET course = ?, city = ? WHERE id = ?")) {
            ps.setString(1, course);
            ps.setString(2, city);
            ps.setInt(3, id);
            return ps.executeUpdate();
        }
    }

    public int delete(int id) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("DELETE FROM student WHERE id = ?")) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }

    private Student toStudent(ResultSet rs) throws SQLException {
        return new Student(rs.getInt("id"), rs.getString("roll_no"), rs.getString("name"),
                rs.getString("course"), rs.getString("city"));
    }
}
