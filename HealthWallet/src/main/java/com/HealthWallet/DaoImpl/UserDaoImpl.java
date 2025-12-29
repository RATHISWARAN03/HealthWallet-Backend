package com.HealthWallet.DaoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

import com.HealthWallet.Dao.UserDao;
import com.HealthWallet.model.Users;
import com.HealthWallet.util.DBconnection;

public class UserDaoImpl implements UserDao {
	private static final String GETPASSEMAIL ="SELECT userId, name, email, phone, password, role, created FROM users WHERE email=?";
	private static final String SETUSER = "INSERT INTO `users`(`name`,`email`,`phone`,`password`,`role`,`created`) VALUES (?,?,?,?,?,?)";
	@Override
	public Users getUser(String email) {

	    Users users = null;

	    try (Connection connection = DBconnection.getConnection()) {

	        PreparedStatement statement =
	            connection.prepareStatement(GETPASSEMAIL);

	        statement.setString(1, email);
	        ResultSet rs = statement.executeQuery();

	        if (rs.next()) {
	            users = new Users();
	            users.setUserId(rs.getInt("userId"));  
	            users.setName(rs.getString("name"));
	            users.setEmail(rs.getString("email"));
	            users.setPhone(rs.getString("phone"));
	            users.setPassword(rs.getString("password"));
	            users.setRole(rs.getString("role"));
	            users.setCreated(rs.getTimestamp("created"));
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return users;
	}

	@Override
	public boolean setUser(Users user){
		Users users = new Users();
		try(Connection connection = DBconnection.getConnection()) {
			PreparedStatement statement = connection.prepareStatement(SETUSER);
			statement.setString(1, user.getName());
			statement.setString(2, user.getEmail());
			statement.setString(3, user.getPhone());
			statement.setString(4, user.getPassword());
			statement.setString(5, user.getRole());
			statement.setTimestamp(6, new Timestamp(System.currentTimeMillis()));
			return statement.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

}
