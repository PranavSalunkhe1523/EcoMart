package com.example.demo.service;

import com.example.demo.entity.User;

public interface UserService {

	public boolean doResiter(User user);
	
	public User dologin(String gmail, String password);

	public User findByEmail(String name);

	long countAllUsers();

	public Object getAllUsers();
}
