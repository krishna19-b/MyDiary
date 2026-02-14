package com.spring.myDiary.business;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.spring.myDiary.dao.UserDaoInterface;
import com.spring.myDiary.entities.User;
@Component
public class UserBusinessInterfaceImp implements UserBusinessInterface{
	@Autowired
    UserDaoInterface userDaoInterface;
	@Override
	public void save(User user) {
	  userDaoInterface.save(user);
		
	}

	@Override
	public void update(User user) {
		// TODO Auto-generated method stub
		userDaoInterface.update(user);
		
	}

	@Override
	public User findById(int id) {
		// TODO Auto-generated method stub
		User user=userDaoInterface.findById(id);
		return user;
	}

	@Override
	public User findByUser(String username) {
		return userDaoInterface.findByUser(username);
	}

}
