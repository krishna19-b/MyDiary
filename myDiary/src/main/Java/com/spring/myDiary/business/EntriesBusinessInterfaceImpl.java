package com.spring.myDiary.business;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.spring.myDiary.dao.EntriesDao;
import com.spring.myDiary.entities.Entries;
@Component
public class EntriesBusinessInterfaceImpl implements EntriesBusinessInterface {
  @Autowired
  EntriesDao entriesDao;
	@Override
	public void save(Entries user) {
		// TODO Auto-generated method stub
		entriesDao.save(user);

	}

	@Override
	public void update(Entries user) {
		// TODO Auto-generated method stub
		entriesDao.update(user);

	}

	@Override
	public Entries findById(int id) {
		// TODO Auto-generated method stub
		return entriesDao.findById(id);
	}

	@Override
	public List<Entries> getByUserId(int id) {
		// TODO Auto-generated method stub
		return entriesDao.getByUserId(id);
	}

	@Override
	public void delete(Entries entries) {
		entriesDao.delete(entries);
		
	}

}
