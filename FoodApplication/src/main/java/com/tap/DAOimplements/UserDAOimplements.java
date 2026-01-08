package com.tap.DAOimplements;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.UserDAO;
import com.tap.DBconnection.DBconnection;
import com.tap.model.User;

public class UserDAOimplements implements UserDAO{
	
	private String ADD_USER="Insert into `user` (`username`,`password`,`email`,`address`,`role`,`createdDate`,`lastLoginDate`) values(?,?,?,?,?,?,?)";
	private String GET_USER = "SELECT * FROM `user` WHERE `userid` = ?";


	@Override
	public void addUser(User u) {
		Connection connection=DBconnection.getConnection();
		try {
		PreparedStatement preparedstatement=connection.prepareStatement(ADD_USER);
		preparedstatement.setString(1,u.getUsername());
		preparedstatement.setString(2, u.getPassword());
		preparedstatement.setString(3, u.getEmail());
		preparedstatement.setString(4, u.getAddress());
		preparedstatement.setString(5, u.getRole());
		preparedstatement.setTimestamp(6, new Timestamp(System.currentTimeMillis()));
		preparedstatement.setTimestamp(7, new Timestamp(System.currentTimeMillis()));
		
         preparedstatement.executeUpdate();
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public User getUser(int id) {
		Connection connection=DBconnection.getConnection();
		User u=null;
		
		try {
			PreparedStatement preparedstatement=connection.prepareStatement(GET_USER);
			preparedstatement.setInt(1, id);
			ResultSet rs=preparedstatement.executeQuery();
			while(rs.next()) {
				int userId=rs.getInt("userid");
				String username=rs.getString("username");
				String password=rs.getString("password");
				String email=rs.getString("email");
				String address=rs.getString("address");
				String role=rs.getString("role");
				
				u=new User(userId,username,password,email,address,role);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return u;
	}


	@Override
	public void updateUser(User u) {
		String UPDATE_USER="update `user` set `password` = ?, `email` = ?, `address` = ?, `role` = ?  where `userid` = ? ";
		Connection connection=DBconnection.getConnection();
		try {
			PreparedStatement preparedstatement=connection.prepareStatement(UPDATE_USER);
			preparedstatement.setString(1, u.getPassword());
			preparedstatement.setString(2, u.getEmail());
			preparedstatement.setString(3, u.getAddress());
			preparedstatement.setString(4, u.getRole());
			preparedstatement.setInt(5, u.getUserId());
			
			preparedstatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void deleteUser(int id) {
		String DELETE_USER="delete from `user` where `userid` = ?";
		Connection connection=DBconnection.getConnection();
		try {
			PreparedStatement preparedstatement=connection.prepareStatement(DELETE_USER);
			preparedstatement.setInt(1, id);
			preparedstatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
	}

	@Override
	public List<User> getAllUser() {
		
		    String GET_ALL_USERS = "SELECT * FROM `user`";

		    List<User> userList = new ArrayList<>();
		    Connection connection = DBconnection.getConnection();

		    try {
		        PreparedStatement preparedstatement = connection.prepareStatement(GET_ALL_USERS);
		        ResultSet rs = preparedstatement.executeQuery();

		        while (rs.next()) {

		            User u = new User();
		            u.setUserId(rs.getInt("userid"));
		            u.setUsername(rs.getString("username"));
		            u.setPassword(rs.getString("password"));
		            u.setEmail(rs.getString("email"));
		            u.setAddress(rs.getString("address"));
		            u.setRole(rs.getString("role"));
		            u.setCreateDate(rs.getTimestamp("createdDate"));
		            u.setLastLoginDate(rs.getTimestamp("lastLoginDate"));

		            userList.add(u);
		        }

		    } catch (SQLException e) {
		        e.printStackTrace();
		    }

		    return userList;
	}
	private String GET_USER_BY_EMAIL =
	        "SELECT * FROM `user` WHERE `email` = ?";

	@Override
	public User getUserByEmail(String email) {
	    Connection connection = DBconnection.getConnection();
	    User u = null;

	    try {
	        PreparedStatement ps =
	                connection.prepareStatement(GET_USER_BY_EMAIL);
	        ps.setString(1, email);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            u = new User();
	            u.setUserId(rs.getInt("userid"));
	            u.setUsername(rs.getString("username"));
	            u.setPassword(rs.getString("password"));
	            u.setEmail(rs.getString("email"));
	            u.setAddress(rs.getString("address"));
	            u.setRole(rs.getString("role"));
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return u;
	}



}
