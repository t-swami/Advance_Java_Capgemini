package com.lpu.boot2.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.lpu.boot2.entity.Employee;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Integer>{
	
	List<Employee> findByName(String name);
	List<Employee> findByDepartment(String name);
	Employee findByPhone(long phone);
	Employee findByEmail(String email);
	
	@Query(nativeQuery=true, value="select * from employee where salary between :min and :max")
	List<Employee> findEmployeeBySalaryRange(double min, double max);
	
	@Query(nativeQuery=true, value="select e from employee e where e.salary = (select max(e1.salary) from employee e1)")
	List<Employee> findEmployeesWithMaxSal();
	
	
	@Query(nativeQuery=true, value="select e from employee e where e.salary = (select min(e1.salary) from employee e1)")
	List<Employee> findEmployeesWithMinSal();
	
	@Query(nativeQuery=true, value="select * from employee where department = :depatment and salary>= :salary")
	List<Employee> findEmployeesByDepartmentAndSalary(String department, double salary);
	
	
}
