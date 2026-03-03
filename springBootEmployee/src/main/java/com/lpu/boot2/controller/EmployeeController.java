package com.lpu.boot2.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lpu.boot2.entity.Employee;
import com.lpu.boot2.service.EmployeeService;

@RestController
@RequestMapping("/api")
public class EmployeeController {

	@Autowired
	private EmployeeService es;

	@PostMapping("/employees")
	public Employee saveEmployee(@RequestBody Employee e) {
		return es.saveEmployee(e);
	}
	@GetMapping("/employees")
	public List<Employee> getEmployees() {
		return es.findAllEmployees();
	}
	@GetMapping("/employee")
	public Employee findEmployeeById(@RequestParam int id) {
		return es.findById(id);
	}
	@DeleteMapping("/employees")
	public void deleteEmployee(@RequestBody Employee e) {
		es.deleteEmployee(e);
	}
	
	@GetMapping("/employees/search")
	public List<Employee> findEmployeeByName1(@RequestParam String name) {
		return es.findByEMployeeName(name);
	}
	@GetMapping("/employees/search1")
	public List<Employee> findEmployeeByDepartment1(@RequestParam String department) {
		return es.findByDepartment(department);
	}
	@GetMapping("/employees/search2")
	public Employee findEmployeeByPhone1(@RequestParam long phone) {
		return es.findByPhone(phone);
	}
	@GetMapping("/employees/search3")
	public Employee findEmployeeByEmail1(@RequestParam String email) {
		return es.findByEmail(email);
	}
	
	
	
	//2nd 
	
	@PutMapping("/employees")
	public Employee updateEmployee(@RequestParam int id, @RequestBody Employee e) {
		return es.updateEmployee(id, e);
	}
	
	@GetMapping("/employees/search4")
	public List<Employee> findEmployeeInsalRange(@RequestParam double min, @RequestParam double max){
		return es.findEmployeeBySalaryRange(min, max);
	}
	
	
	@GetMapping("employees/max-salary")
	public List<Employee> findEmployeeWithMaxSal(){
		return es.findEmployeesWithMaxSal();
	}
	
	@GetMapping("employees/min-salary")
	public List<Employee> findEmployeeWithMinSal(){
		return es.findEmployeesWithMinSal();
	}
	
	@GetMapping("employees/search5")
	public List<Employee> findEmployeeBydeptAndSalRange(String department, double salary){
		return es.findEmployeesByDepartmentAndSalary(department, salary);
	}
}
