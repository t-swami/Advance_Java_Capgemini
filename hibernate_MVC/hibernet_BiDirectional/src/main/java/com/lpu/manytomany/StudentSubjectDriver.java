package com.lpu.manytomany;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class StudentSubjectDriver {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Subjects sub1 = new Subjects();
		Subjects sub2 = new Subjects();
		
		sub1.setId(11);
		sub1.setName("Java");
		sub1.setTrainer("Ravi");
		
		sub2.setId(12);
		sub2.setName("Hibernet");
		sub2.setTrainer("Sandeep");
		
		List<Subjects> listsub = new ArrayList<>();
		listsub.add(sub1);
		listsub.add(sub2);
		Students s1 = new Students();
		Students s2 = new Students();
		
		s1.setId(1);
		s1.setName("Rishi");
		s1.setPhone(23384389l);
		
		s2.setId(2);
		s2.setName("Ramu");
		s2.setPhone(4968594389l);
		
		List<Students> liststu = new ArrayList<>();
		liststu.add(s1);
		liststu.add(s2);
		
		sub1.setStu(liststu);
		sub2.setStu(liststu);
		s1.setSub(listsub);
		s2.setSub(listsub);
		
		Students s = em.find(Students.class, 1);
		
		
		et.begin();
		for(Subjects sub : s.getSub()) {
			if(sub.getName().equalsIgnoreCase("java")) {
				sub.setTrainer("Sandeep");
				em.merge(sub);
			}
			
		}
		
		//save
//		em.persist(sub1);
//		em.persist(sub2);
//		em.persist(s1);
//		em.persist(s2);
		et.commit();
	}
}
