

package com.jdbc.project;

import java.sql.*;

public class StudentDAO {

    // 🔹 INSERT
    public void insertStudent(String name, String email) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO student(name, email) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setString(2, email);

            ps.executeUpdate();

            System.out.println("Student Inserted Successfully ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔹 VIEW
    public void getAllStudents() {

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM student";
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " " +
                                rs.getString("name") + " " +
                                rs.getString("email")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔹 UPDATE
    public void updateStudent(int id, String name) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "UPDATE student SET name=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setInt(2, id);

            ps.executeUpdate();

            System.out.println("Student Updated ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔹 DELETE
    public void deleteStudent(int id) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "DELETE FROM student WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Student Deleted ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}