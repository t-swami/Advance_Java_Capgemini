package com.lpu.test;

import org.junit.jupiter.api.Test;

import com.lpu.service.StudentService;

public class StudentServiceTest {
	static StudentService service;
	
	@Test
	public void test_registerstudent() {
		
		service.registerStudent(null, 0, 0)
	}
}
