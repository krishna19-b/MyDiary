package com.spring.myDiary.dao;

import java.util.List;

import org.springframework.transaction.annotation.Transactional;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.stereotype.Component;

import com.spring.myDiary.entities.User;
@Component
public class UserDaoInterfaceImp implements UserDaoInterface{
	
	@Autowired
	HibernateTemplate hibernateTemplate;

	@Override
	@Transactional(readOnly = false)
	public void save(User user) {
		hibernateTemplate.save(user);
		
	}

	@Override
	@Transactional(readOnly = false)
	public void update(User user) {
		// TODO Auto-generated method stub
		hibernateTemplate.update(user);
		
	}

	@Override
	public User findById(int id) {
		User user=hibernateTemplate.get(User.class, id);
		return user;
	}

	@Override
	public User findByUser(String username) {

	    DetachedCriteria criteria = DetachedCriteria.forClass(User.class);
	    criteria.add(Restrictions.eq("username", username));

	    List<User> list = (List<User>) hibernateTemplate.findByCriteria(criteria);

	    if (list != null && !list.isEmpty()) {
	        return list.get(0);
	    }

	    return null;
	}
}
