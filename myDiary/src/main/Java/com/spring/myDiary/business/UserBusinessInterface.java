package com.spring.myDiary.business;

import com.spring.myDiary.entities.User;

public interface UserBusinessInterface {
		  void save(User user);
		  void update(User user);
		  User findById(int id);
		  User findByUser(String username);
}
