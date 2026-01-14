package com.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;

import com.model.User;
import com.utilhibernate.UserUtil;

public class Userdao {
	
	public void saveUser(User user)
	{
		
		EntityManager em = UserUtil.getEntityManger();
		EntityTransaction ex = em.getTransaction();
		
		try {
			ex.begin();
			em.persist(user);
			ex.commit();
		}
		catch(Exception e){
			
		}
		finally {
			UserUtil.getClose();
		}
		
	}
	
	public User getUserByusernamepass(String username,String password)
	{
		EntityManager em = UserUtil.getEntityManger();
		User user = null ;
		try {
		    TypedQuery<User> query = em.createQuery( "FROM User u WHERE u.username = :username AND u.password = :password"  ,User.class);
		    query.setParameter("username", username);
		    query.setParameter("password", password);
		    
		     user = query.getSingleResult();
		 }
		catch (Exception e) {
			user = null;
		}
		finally {
			UserUtil.getClose();
		}
		return user ;
	}

	
	
}
