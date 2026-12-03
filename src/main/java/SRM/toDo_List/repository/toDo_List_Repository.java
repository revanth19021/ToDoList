
package SRM.toDo_List.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import SRM.toDo_List.model.TaskModel;

@Repository
public class toDo_List_Repository {

    @Value("${spring.datasource.url}")
    private String url;

    @Value("${spring.datasource.username}")
    private String dbUsername;

    @Value("${spring.datasource.password}")
    private String dbPassword;

    public int addTask(TaskModel task) throws SQLException {

        String query = "INSERT INTO tasks(taskname, status, user_id) VALUES(?, ?, ?)";

        try (
            Connection con = DriverManager.getConnection(url, dbUsername, dbPassword);
            PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setString(1, task.getTaskname());
            ps.setString(2, task.getStatus());
            ps.setInt(3, task.getUser_id());

            return ps.executeUpdate();
        }
    }

    public int updateTask(TaskModel task) throws SQLException {

        String query = "UPDATE tasks SET taskname=?, status=? WHERE task_id=? AND user_id=?";

        try (
            Connection con = DriverManager.getConnection(url, dbUsername, dbPassword);
            PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setString(1, task.getTaskname());
            ps.setString(2, task.getStatus());
            ps.setInt(3, task.getTask_id());
            ps.setInt(4, task.getUser_id());

            return ps.executeUpdate();
        }
    }

   
    public int deleteTask(int task_id, int user_id) throws SQLException {

        String query = "DELETE FROM tasks WHERE task_id=? AND user_id=?";

        try (
            Connection con = DriverManager.getConnection(url, dbUsername, dbPassword);
            PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setInt(1, task_id);
            ps.setInt(2, user_id);

            return ps.executeUpdate();
        }
    }
}
