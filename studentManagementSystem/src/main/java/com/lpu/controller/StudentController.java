package com.lpu.controller;

import java.util.*;

import com.lpu.entity.Course;
import com.lpu.entity.Student;
import com.lpu.service.CourseService;
import com.lpu.service.StudentService;

public class StudentController {
	private static StudentService service = new StudentService();
	private static CourseService cservice = new CourseService();
	public static void main(String[] args) {
//		service.registerStudent("Rishi", 25, 78);
//		service.registerStudent("Raju", 22, 88);
//		service.registerStudent("poori", 55, 65);
//		service.updateMarks(1, 35.655);
//		Student s = service.getStudent(1);
//		System.out.println(s);
//		service.deleteStudent(1);
		List<Course> c = new ArrayList<>();
		c.add(cservice.registerCourse("hibernet", "sandeep"));
		service.giveCourse(2, c);
	}
}
