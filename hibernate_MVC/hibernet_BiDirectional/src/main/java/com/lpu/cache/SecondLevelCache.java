package com.lpu.cache;

import com.lpu.manytomany.Students;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class SecondLevelCache {

	public static void main(String args[]) {
		
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		EntityTransaction transaction=em.getTransaction();
		
		Students s1=new Students(10,"raju");
		transaction.begin();
		em.persist(s1);
		transaction.commit();
		
		  Students s2=em.find(Students.class, 10); // DB hit
		  Students s3=em.find(Students.class, 10); // first level cache
		  
		  EntityManager em1=emf.createEntityManager();
		  
		  Students s4=em1.find(Students.class, 10); // second level cache
		  Students s5=em1.find(Students.class, 10); // second level cache
//		  
		  
	}
}