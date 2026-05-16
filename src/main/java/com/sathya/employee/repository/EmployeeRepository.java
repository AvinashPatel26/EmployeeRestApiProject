package com.sathya.employee.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sathya.employee.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

	// method for finding by email
	Optional<Employee> findByEmail(String email);
	// method for finding the employee by gender
	List<Employee> findByGender(String gender);
	// method for finding the employee by gender or department
	List<Employee> findByDeptOrGender(String dept, String gender);
	// method for finding the employee by gender and department
	List<Employee> findByDeptAndGender(String dept, String gender);
	// method for finding the emloyee greater than min salary
	List<Employee> findBySalaryGreaterThan(double minSalary);
	// method for finding the emloyee greater than min salary
	List<Employee> findBySalaryLessThan(double maxSalary);
	// method for finding the emloyee between min and max salary salary
	List<Employee> findBySalaryBetween(double minSalary, double maxSalary);

}
