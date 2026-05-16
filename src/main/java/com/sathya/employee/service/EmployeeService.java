package com.sathya.employee.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sathya.employee.exception.EmployeeNotFoundException;
import com.sathya.employee.exception.IllegalDepartmentArgumentException;
import com.sathya.employee.exception.MethodControllerAdvice;
import com.sathya.employee.model.Employee;
import com.sathya.employee.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final MethodControllerAdvice methodControllerAdvice;

  

	@Autowired
	 EmployeeRepository employeeRepository;


    EmployeeService(MethodControllerAdvice methodControllerAdvice) {
        this.methodControllerAdvice = methodControllerAdvice;
    }

    

	public Employee saveEmployeeData(Employee employee) {
		// 1. Validate Department
		if (employee.getDept() == null ||
				(!employee.getDept().equalsIgnoreCase("HR") &&
						!employee.getDept().equalsIgnoreCase("DEV") &&
						!employee.getDept().equalsIgnoreCase("TESTER"))) {
			throw new IllegalDepartmentArgumentException("Department is not valid");
		}

		// 2. HR Name validation
		if (employee.getDept().equalsIgnoreCase("HR")) {
			String name = employee.getName();
			if (name == null || name.isEmpty() || !Character.isUpperCase(name.charAt(0))) {
				throw new RuntimeException("HR employee name must start with a capital letter");
			}
		}

		// 3. Salary > 30k -> add 10% bonus
		double salary = employee.getSalary();
		if (salary > 30000) {
			salary += salary * 0.10;
			employee.setSalary(salary);
		}

		// 4. Calculate PF = 5%
		double pf = salary * 0.05;


		// 5. Calculate Tax = 30%
		double tax = salary * 0.30;


		// 6. Gender validation
		if (employee.getGender() == null ||
				!(employee.getGender().equalsIgnoreCase("Male") ||
						employee.getGender().equalsIgnoreCase("Female"))) {
			throw new RuntimeException("Gender must be either Male or Female");
		}

		// 7. Save and return employee
		return employeeRepository.save(employee);
	}

	public List<Employee> getAllEmployees() {
		return employeeRepository.findAll();
	}

	public Employee getEmployeeById(Long id) {
		Optional<Employee> optionalEmployee = employeeRepository.findById(id);
		return optionalEmployee.orElseThrow(() -> new EmployeeNotFoundException("The employee with "+id+ "is not available"));
	}

	public void deleteById(Long id) {
	    
	    if (employeeRepository.existsById(id)) {
	        employeeRepository.deleteById(id);
	    } else {
	        throw new RuntimeException("The employee with id " + id + " does not exist");
	    }
	}

	public Employee updateEmployeeById(Long id, Employee updateEmployeeDetails) {
		//Based on id get the existing employee
		 Optional<Employee> optionalEmployee =  employeeRepository.findById(id);
		 Employee existingEmployee = optionalEmployee.orElseThrow(() -> new RuntimeException("Employee not found with id " + id));
		 //update the existing employee with new employee
		 existingEmployee.setDept(updateEmployeeDetails.getDept());
		 existingEmployee.setGender(updateEmployeeDetails.getGender());
		 existingEmployee.setName(updateEmployeeDetails.getName());
		 existingEmployee.setSalary(updateEmployeeDetails.getSalary());
		 
		 //save the data 
		return employeeRepository.save(existingEmployee);
	}

	public Employee updateSpecificData(Long id, Map<String, Object> updateDetails) {
		//based on id get the existing employee
		Optional<Employee> optionalEmployee = employeeRepository.findById(id);
		Employee existingEmployee = optionalEmployee.orElseThrow(() -> new RuntimeException("Employee not found with id " + id));
		//updating the details
		updateDetails.forEach((k,v) -> {
			 switch (k) {
			 case "name":
				 existingEmployee.setName((String)v);
				 break;
			 case "salary":
				 existingEmployee.setSalary((double) v);
				 break;
			 case "gender" :
				 existingEmployee.setGender((String) v);
				 break;
			 case "dept" :
				 existingEmployee.setDept((String) v);
				 break;
				 default: throw new IllegalArgumentException("Chose the correct value");
			 }
		});
		return employeeRepository.save(existingEmployee);
	}

	public List<Employee> saveAllEmployee(List<Employee> employees) {
	   List<Employee> saveAll = employeeRepository.saveAll(employees);
	    return saveAll;
	}

	public long getEmpCount() {
		 long count =employeeRepository.count();
		
		return count;
	}

	public void deleteAllEmps() {
		employeeRepository.deleteAll();
		
	}

	public Employee getEmployeeByEmail(String email) {
		Optional<Employee> optionalEmp = employeeRepository.findByEmail(email);
		
		return optionalEmp.orElseThrow(() -> new RuntimeException("employee by email" + email +" not exists") );
	}

	public List<Employee> getEmployeeByGender(String gender) {
		List<Employee> employees = employeeRepository.findByGender(gender);
		if(employees.isEmpty()) {
			throw new EmployeeNotFoundException("Employee not exists");
		}
		return employees;
	}

	public List<Employee> getEmployeeByDeptOrGender(String dept, String gender) {
		List<Employee> employees = employeeRepository.findByDeptOrGender(dept, gender);
		if(employees.isEmpty()) {
			throw new EmployeeNotFoundException("Employee not exists");
		}
		return employees;
	}
	
	 public List<Employee> getEmployeeByDeptAndGender(String dept, String gender) {
		 List<Employee> employees = employeeRepository.findByDeptAndGender(dept, gender);
		 if(employees.isEmpty()) {
				throw new EmployeeNotFoundException("Employee not exists");
			}
	        return employees;
	    }

	 public List<Employee> getEmployeeBySalaryGreater(double salary) {
		List<Employee> employees = employeeRepository.findBySalaryGreaterThan(salary);
		if(employees.isEmpty()) {
			throw new EmployeeNotFoundException("Employee not exists");
		}
		return employees;
	 }



	 public List<Employee> getEmployeeBySalaryLess(double salary) {
		 List<Employee> employees = employeeRepository.findBySalaryLessThan(salary);
		 if(employees.isEmpty()) {
				throw new EmployeeNotFoundException("Employee not exists");
			}
			return employees;
	 }



	 public List<Employee> getEmployeeBySalaryBetween(double minSalary, double maxSalary) {
		List<Employee> employees = employeeRepository.findBySalaryBetween(minSalary, maxSalary);
		if(employees.isEmpty()) {
			throw new EmployeeNotFoundException("Employee not exists");
		}
		return employees;
	 }


//	public Employee updateSpecificEmployeeData(Long id, Employee updateSpecificDetails) {
//		//based on id get the existing employee
//		Optional<Employee> optionalEmployee = employeeRepository.findById(id);
//		Employee existingEmployeeDetails = optionalEmployee.orElseThrow(() -> new RuntimeException("Employee not found with id " + id));
//		//update the existing details with new details
//		if(updateSpecificDetails.getName() != null) {
//			existingEmployeeDetails.setName(updateSpecificDetails.getName());
//		}
//		if(updateSpecificDetails.getDept() != null) {
//			existingEmployeeDetails.setDept(updateSpecificDetails.getDept());
//		}
//		if(updateSpecificDetails.getGender() != null) {
//			existingEmployeeDetails.setGender(updateSpecificDetails.getGender());
//		}
//		if(updateSpecificDetails.getSalary() != 0) {
//			existingEmployeeDetails.setSalary(updateSpecificDetails.getSalary());
//		}
//		//save the data
//		return employeeRepository.save(existingEmployeeDetails);
	
	
	}

	
		
	

	
	
