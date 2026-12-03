package SRM.toDo_List.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import SRM.toDo_List.model.UserModel;

@Repository
public class UserRepository {
	@Value("${spring.datasource.url}")
	private String url;
	
	@Value("${spring.datasource.username}")
	private String username;
	
	@Value("${spring.datasource.password}")
	private String password;
	

	public int registerUser(UserModel user) throws SQLException {

	    String query = "INSERT INTO users(username, email, password) VALUES(?, ?, ?)";

	    try (
	        Connection con = DriverManager.getConnection(url, username, password);
	        PreparedStatement ps = con.prepareStatement(query)
	    ) {

	        ps.setString(1, user.getUsername());
	        ps.setString(2, user.getEmail());
	        ps.setString(3, user.getPassword());

	        int result = ps.executeUpdate();

	        return result;
	    }
	}

public UserModel loginUser(UserModel user) throws SQLException {

    String query = "SELECT * FROM users WHERE username=? AND password=?";

    try {

        Connection con = DriverManager.getConnection(url, username, password);

        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, user.getUsername());
        ps.setString(2, user.getPassword());

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            UserModel u = new UserModel(
                rs.getInt("user_id"),
                rs.getString("username"),
                rs.getString("email"),
                rs.getString("password")
            );
            return u;
        }
        return null;

    } catch (SQLException e) {
        e.printStackTrace();
        return null;
    }
    
}


}
