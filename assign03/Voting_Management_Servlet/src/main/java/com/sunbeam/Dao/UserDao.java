package com.sunbeam.Dao;

import java.util.List;

import com.sunbeam.pojos.User;

public interface UserDao extends AutoCloseable {
	List<User> findAllUsers() throws Exception;

	User findUserById(int id) throws Exception;

	User findUserByEmail(String email) throws Exception;

	int saveUser(User u) throws Exception;

	int updateUser(User u) throws Exception;

	int deleteUserById(int userId) throws Exception;

}
