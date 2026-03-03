package com.lpu.service;

import com.lpu.dao.CourseDao;
import com.lpu.entity.Course;

public class CourseService {
	private CourseDao cd = new CourseDao();
	
	public Course registerCourse(String name, String trainer) {
		Course c = new Course(name, trainer);
		return cd.saveCourse(c);
	}
	
	public Course getCourse(int id) {
		Course c1 = cd.findCourseById(id);
		if(c1==null) {
			throw new IllegalArgumentException("course not found");
		}
		return c1;
	}
	
	public void updateTrainer(int id, String newTrainer) {
		cd.updateCoursetrainer(id, newTrainer);
	}
	
	public void deleteCourse(int id) {
		cd.deleteCourseById(id);
	}
}
