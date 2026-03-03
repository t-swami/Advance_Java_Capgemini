package com.lpu.service;

import java.util.List;

import com.lpu.dao.StudentDao;
import com.lpu.entity.Course;
import com.lpu.entity.Student;

public class StudentService {
	
	private StudentDao dao = new StudentDao();
	
	public Student registerStudent(String name, int age, double marks) {
		if(age<18 || age>100) {
			throw new IllegalArgumentException("Student must be 18");
		}
		if(marks<0 && marks>100) {
			throw new IllegalArgumentException("Invalid marks");
		}
		
		Student s = new Student(name, age, marks);
		return dao.saveStudent(s);
	}
		
	public Student getStudent(int id) {
		Student s1 = dao.findStudentById(id);
		if(s1==null) {
			throw new IllegalArgumentException("student not found");
		}
		return s1;
	}
	
	public void updateMarks(int id, double newMarks) {
//		Student s1 = dao.findStudentById(id);
		if(newMarks<0 || newMarks>100) {
			throw new IllegalArgumentException("invalid marks");
		}
		dao.updateStudentMarks(id, newMarks);
	}
	
	public void deleteStudent(int id) {
		dao.deleteStudentById(id);
	}
	
	public void giveCourse(int id, List<Course> c) {
		dao.giveCourseToStudent(id, c);
	}
}
