package com.lpu.test;

import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import com.lpu.entity.Student;

public class DemoTest {
	
	@BeforeAll
	public static void m1() {
		System.out.println("before all");
	}
	@BeforeEach
	public void m2() {
		System.out.println("before each test method");
	}
	@AfterAll
	public static void m3() {
		System.out.println("after all");
	}
	@AfterEach
	public void m4() {
		System.out.println("After each test method");
	}
	
	@Test
	public void demo1() {
		Assertions.assertEquals("xyz", "xyz");
	}
	@Test
	public void demo2() {
//		Assertions.assertNotNull(88);
		Assertions.assertNotNull(null, "null value not allowed");
	}
	@Test
	public void demo3() {
		Assertions.assertThrows(ArithmeticException.class, ()->{
			int res = 9/0;
		});
	}
	
	@Test
	public void demo4() {
		Assertions.assertDoesNotThrow(() ->{
			
		});
	}
	@Test
	public void demo5() {
//		String s1 = "savd";
//		String s2 = "savd";
//		Assertions.assertSame(s1, s2);	
		
		Student s1 = new Student();
		Student s2 = new Student();
		Assertions.assertSame(s1, s2);
	}
	@Test
	public void demo6() {
		int age = 17;
		if(age<18) {
			fail("age is less then 18");
		}
	}
	@Test
	public void demo7() {
		int[] arr1 = {10, 20};
		int[] arr2 = {10,20};
		Assertions.assertArrayEquals(arr1, arr2);
	}
	@Test
	public void demo8() {
		boolean res = true;
		Assertions.assertTrue(res);
	}
	@Test
	public void demo9() {
		boolean res = true;
		Assertions.assertFalse(res);
	}
	@ParameterizedTest
	@CsvSource({"2, 3, 5", "2, 3, 6", "10, 33, 43"})
	public void testAddition(int a, int b, int ex) {
		int res = a+b;
		Assertions.assertEquals(ex, res);
	}
}
