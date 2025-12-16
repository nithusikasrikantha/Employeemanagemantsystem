package employee.management.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import employee.management.model.Leave;
import employee.management.model.DBConnection;
import employee.management.model.Employee;




public class LeaveDAO {
    public void addLeave(employee.management.model.Leave leave) throws SQLException {
        String sql = "INSERT INTO leaves (employee_name, leave_type, from_date, to_date, reason, status) VALUES (?, ?, ?, ?, ?, 'PENDING')";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, leave.getEmployeeName());
            stmt.setString(2, leave.getLeaveType());
            stmt.setString(3, leave.getFromDate());
            stmt.setString(4, leave.getToDate());
            stmt.setString(5, leave.getReason());
            stmt.executeUpdate();
        }
    }

    public void updateLeave(Leave leave) throws SQLException {
        String sql = "UPDATE leaves SET leave_type = ?, from_date = ?, to_date = ?, reason = ?, status = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, leave.getLeaveType());
            stmt.setString(2, leave.getFromDate());
            stmt.setString(3, leave.getToDate());
            stmt.setString(4, leave.getReason());
            stmt.setString(5, leave.getStatus());
            stmt.setInt(6, leave.getId());
            stmt.executeUpdate();
        }
    }

    public void deleteLeave(int id) throws SQLException {
        String sql = "DELETE FROM leaves WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    public List<Leave> getAllLeaves() throws SQLException {
        List<Leave> leaves = new ArrayList<>();
        String sql = "SELECT * FROM leaves";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Leave leave = new Leave(
                    rs.getInt("id"),
                    rs.getString("employee_name"),
                    rs.getString("leave_type"),
                    rs.getString("from_date"),
                    rs.getString("to_date"),
                    rs.getString("reason"),
                    rs.getString("status")
                );
                leaves.add(leave);
            }
        }
        return leaves;
    }

    public Leave getLeaveById(int id) throws SQLException {
        String sql = "SELECT * FROM leaves WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Leave(
                        rs.getInt("id"),
                        rs.getString("employee_name"),
                        rs.getString("leave_type"),
                        rs.getString("from_date"),
                        rs.getString("to_date"),
                        rs.getString("reason"),
                        rs.getString("status")
                    );
                }
            }
        }
        return null;
    }
}