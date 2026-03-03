package com.lpu.onetoone;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class AadharPersonDriver {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Person p = new Person();
		p.setId(10);
		p.setName("jotham");
		
		Aadhar a = new Aadhar();
		a.setId(101);
		a.setLoc("vizag");
		
		p.setAdhar(a);
		a.setPerson(p);
		
		et.begin();
		em.persist(a);
		em.persist(p);
		et.commit();
	}
}
