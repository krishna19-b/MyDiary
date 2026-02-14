package com.spring.myDiary.dao;

import com.spring.myDiary.entities.User;

import java.util.List;

public interface UserDaoInterface {
  void save(User user);
  void update(User user);
  User findById(int id);
  User findByUser(String username);
}
