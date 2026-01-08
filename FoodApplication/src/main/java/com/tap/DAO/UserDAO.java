package com.tap.DAO;

import java.util.List;

import com.tap.model.User;

public interface UserDAO {
	

	void addUser(User u);
	User getUser(int id);
	User getUserByEmail(String email);
	void updateUser(User u);
	void deleteUser(int id);
	List<User>getAllUser();

}
