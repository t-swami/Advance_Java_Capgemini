package com.lpu.boot2.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lpu.boot2.entity.Employee;
import com.lpu.boot2.repository.EmployeeRepo;

@Service
public class EmployeeService {
	private EmployeeRepo er;

	@Autowired
	public EmployeeService(EmployeeRepo er) {
		super();
		this.er = er;
	}
	
	public Employee saveEmployee(Employee e) {
		return er.save(e);
	}
	
	public List<Employee> findAllEmployees(){
		return er.findAll();
	}
	
	public Employee findById(int id) {
		return er.findById(id).orElse(null);
	}
	
	public void deleteEmployee(Employee e) {
		er.delete(e);
	}
	

	public List<Employee> findByEMployeeName(String name){
		return er.findByName(name);
	}
    public List<Employee> findByDepartment(String name){
    	return er.findByDepartment(name);
    }
	public Employee findByPhone(long phone) {
		return er.findByPhone(phone);
	}
	public Employee findByEmail(String email) {
		return er.findByEmail(email);
	}
	
	public Employee updateEmployee(int id, Employee e) {
		Employee e1 = er.findById(id).orElse(null);
		if(e1 != null) {
			e1.setName(e.getName());
			e1.setPhone(e.getPhone());
			e1.setEmail(e.getEmail());
			e1.setSalary(e.getSalary());
			e1.setDepartment(e.getDepartment());
		}
		
		return e;
	}
	
	public List<Employee> findEmployeeBySalaryRange(double min, double max){
		return er.findEmployeeBySalaryRange(min, max);
	}
	
	public List<Employee> findEmployeesWithMaxSal(){
		return er.findEmployeesWithMaxSal();
	}
	
	
	public List<Employee> findEmployeesWithMinSal(){
		return er.findEmployeesWithMinSal();
	}
	
	public List<Employee> findEmployeesByDepartmentAndSalary(String department, double salary){
		return er.findEmployeesByDepartmentAndSalary(department, salary);
	}
}
