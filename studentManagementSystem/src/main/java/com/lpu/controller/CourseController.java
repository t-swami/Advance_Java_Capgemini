package com.lpu.controller;

import com.lpu.entity.Course;
import com.lpu.service.CourseService;

public class CourseController {
	private static CourseService cservice = new CourseService();
	public static void main(String[] args) {

		// save
		cservice.registerCourse("java", "ravi");
		cservice.registerCourse("sql", "vaishnav");
//		// update
//		cservice.updateTrainer(1, "sandeep");
//		// delete
//		cservice.deleteCourse(1);
//		// find
//		Course c = cservice.getCourse(1);
//		System.out.println(c);
	}
}
