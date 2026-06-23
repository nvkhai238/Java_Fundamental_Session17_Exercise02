package business;

import jdbc.DatabaseConnection;
import model.Task;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TaskManagement {

    public void addTask(String taskName, String status) throws SQLException {
        String sql = "CALL add_task(?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             CallableStatement stmt = conn.prepareCall(sql)) {
            stmt.setString(1, taskName);
            stmt.setString(2, status);
            stmt.execute();
        }
    }

    // function tra ve bang nen dung select
    public List<Task> listTasks() throws SQLException {
        List<Task> tasks = new ArrayList<>();
        String sql = "SELECT * FROM list_tasks()";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                tasks.add(new Task(rs.getInt("id"), rs.getString("task_name"), rs.getString("status")));
            }
        }
        return tasks;
    }

    public void updateTaskStatus(int taskId, String status) throws SQLException {
        String sql = "CALL update_task_status(?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             CallableStatement stmt = conn.prepareCall(sql)) {
            stmt.setInt(1, taskId);
            stmt.setString(2, status);
            stmt.execute();
        }
    }

    public void deleteTask(int taskId) throws SQLException {
        String sql = "CALL delete_task(?)";
        try (Connection conn = DatabaseConnection.getConnection();
             CallableStatement stmt = conn.prepareCall(sql)) {
            stmt.setInt(1, taskId);
            stmt.execute();
        }
    }

    public List<Task> searchTaskByName(String taskName) throws SQLException {
        List<Task> tasks = new ArrayList<>();
        String sql = "SELECT * FROM search_task_by_name(?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, taskName);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    tasks.add(new Task(rs.getInt("id"), rs.getString("task_name"), rs.getString("status")));
                }
            }
        }
        return tasks;
    }

    // tra ve mang gom 2 phan tu: [0] la so luong da hoan thanh, [1] la so luong chua hoan thanh
    public int[] taskStatistics() throws SQLException {
        int[] stats = new int[2];
        String sql = "SELECT * FROM task_statistics()";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                stats[0] = rs.getInt("done_count");
                stats[1] = rs.getInt("pending_count");
            }
        }
        return stats;
    }
}