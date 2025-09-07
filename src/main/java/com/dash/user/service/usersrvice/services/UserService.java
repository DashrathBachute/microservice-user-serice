package com.dash.user.service.usersrvice.services;

import java.util.List;

import com.dash.user.service.usersrvice.entity.User;

public interface UserService {
	
	
	 public User save(User user);
	 
	 public List<User> getAllUser();
	 
	 public User getUser(String userId);

}
