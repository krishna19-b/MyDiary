package com.spring.myDiary.dao;

import java.util.List;

import com.spring.myDiary.entities.Entries;


public interface EntriesDao {
	void save(Entries user);
	  void update(Entries user);
	  void delete(Entries entries);
	  Entries findById(int id);
	  List<Entries> getByUserId(int id);
}
