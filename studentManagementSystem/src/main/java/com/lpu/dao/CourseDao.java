package com.lpu.dao;

import com.lpu.entity.Course;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class CourseDao {
	
	private EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");

	public Course saveCourse(Course s) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		et.begin();
		em.persist(s);
		et.commit();
		em.close();
		return s;
	}
	
	public void updateCoursetrainer(int id, String newTrainer) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Course s = findCourseById(id);
		
		et.begin();
		if(s != null) {
			s.setTrainer(newTrainer);
			em.merge(s);
		}
		et.commit();
		em.close();
	}
	
	public Course findCourseById(int id) {
		EntityManager em = emf.createEntityManager();
		
		Course s = em.find(Course.class, id);
		em.close();
		return s;
	}
	
	public void deleteCourseById(int id) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Course s = em.find(Course.class, id);
		
		et.begin();
		if(s != null) em.remove(s);
		et.commit();
		em.close();
	}
}
