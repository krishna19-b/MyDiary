package com.spring.myDiary.business;

import java.util.List;

import com.spring.myDiary.entities.Entries;

public interface EntriesBusinessInterface {
	void save(Entries user);
	  void update(Entries user);
	  void delete(Entries entries);
	  Entries findById(int id);
	  List<Entries> getByUserId(int id);
}
