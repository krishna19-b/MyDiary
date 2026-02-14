package com.spring.myDiary.dao;

import java.util.List;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.spring.myDiary.entities.Entries;
@Component
public class EntriesDaoImpl implements EntriesDao {
  
	@Autowired
	HibernateTemplate hibernateTemplate;
	
	@Override
	@Transactional(readOnly=false)
	public void save(Entries entries) {
		// TODO Auto-generated method stub
		hibernateTemplate.save(entries);

	}

	@Override
	@Transactional(readOnly=false)
	public void update(Entries entries) {
		// TODO Auto-generated method stub
		hibernateTemplate.update(entries);

	}

	@Override
	public Entries findById(int id) {
		// TODO Auto-generated method stub
		return hibernateTemplate.get(Entries.class, id);
	}

	@Override
	public List<Entries> getByUserId(int id) {
		// TODO Auto-generated method stub
		 DetachedCriteria criteria = DetachedCriteria.forClass(Entries.class);
		    criteria.add(Restrictions.eq("userid", id));

		    List<Entries> list = (List<Entries>) hibernateTemplate.findByCriteria(criteria);
		    return list;
	}
	@Transactional(readOnly=false)
	public void delete(Entries entries) {
		 hibernateTemplate.delete(entries);
	}

}
