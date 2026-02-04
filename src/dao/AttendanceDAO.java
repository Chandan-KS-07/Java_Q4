package dao;

import java.sql.*;

public class AttendanceDAO {

    public static void markAttendance(int empId, Date date, String status) {
        String sql = "INSERT INTO attendance(emp_id, date, status) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ps.setDate(2, date);
            ps.setString(3, status);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
