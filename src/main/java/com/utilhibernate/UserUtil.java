package com.utilhibernate;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class UserUtil 
{

	private static final EntityManagerFactory emf ;
	static 
	{
		emf = Persistence.createEntityManagerFactory("unit");	
	}
	
	public static EntityManager getEntityManger() {
		return emf.createEntityManager() ;
	}
	
	public static void getClose()
	{
		emf.close();
	}
	
	
	
}