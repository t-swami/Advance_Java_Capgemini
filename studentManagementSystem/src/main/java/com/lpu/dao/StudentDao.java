package com.lpu.dao;

import java.util.List;

import com.lpu.entity.Course;
import com.lpu.entity.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class StudentDao {
	private EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
	
	public Student saveStudent(Student s) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		et.begin();
		em.persist(s);
		et.commit();
		em.close();
		return s;
	}
	
	public void updateStudentMarks(int id, double newMarks) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Student s = em.find(Student.class, id);
		
		et.begin();
		if(s != null) {
			s.setMarks(newMarks);
			em.merge(s);
		}
		et.commit();
		em.close();
	}
	
	public Student findStudentById(int id) {
		EntityManager em = emf.createEntityManager();
		
		Student s = em.find(Student.class, id);
		em.close();
		return s;
	}
	
	public void deleteStudentById(int id) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Student s = em.find(Student.class, id);
		
		et.begin();
		if(s != null) em.remove(s);
		et.commit();
		em.close();
	}
	public void giveCourseToStudent(int id, List<Course> c) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		Student s = em.find(Student.class, id);
		List<Course> courses = s.getCourses();
		courses.addAll(courses);
		et.begin();
		if(s != null) {
			s.setCourses(c);
			em.merge(s);
		}
		et.commit();
		em.close();
	}
}
