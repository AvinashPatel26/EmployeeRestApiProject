package com.sathya.employee.controller;

import java.net.http.HttpResponse.ResponseInfo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.sathya.employee.EmployeeRestApiProjectApplication;
import com.sathya.employee.exception.MethodControllerAdvice;
import com.sathya.employee.model.AppInfo;
import com.sathya.employee.model.Employee;
import com.sathya.employee.repository.EmployeeRepository;
import com.sathya.employee.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    private final MethodControllerAdvice methodControllerAdvice;

    private final EmployeeRestApiProjectApplication employeeRestApiProjectApplication;

	private final EmployeeRepository employeeRepository;

	@Autowired
	private EmployeeService employeeService;

	EmployeeController(EmployeeRepository employeeRepository, EmployeeRestApiProjectApplication employeeRestApiProjectApplication, MethodControllerAdvice methodControllerAdvice) {
		this.employeeRepository = employeeRepository;
		this.employeeRestApiProjectApplication = employeeRestApiProjectApplication;
		this.methodControllerAdvice = methodControllerAdvice;
	}

	 //Save Employee
	@PostMapping("/save")
	public ResponseEntity<Employee> saveEmployee(@RequestBody @Valid Employee employee) {
		Employee savedEmployee = employeeService.saveEmployeeData(employee);
		return ResponseEntity.status(HttpStatus.CREATED)
				.header("info", "Data created successfully")
				.body(savedEmployee);
	}
//	 @PostMapping("/save")
//	 public ResponseEntity<EntityModel<Employee>> saveEmployee(@RequestBody Employee employee) 
//	 {
//	 Employee emp = employeeService.saveEmployeeData(employee);
//	 
//	  
//	 EntityModel <Employee> entityModel = EntityModel.of(emp);
//	  
//	 entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).getEmployeeById(emp.getId()))
//	 .withSelfRel()); // Get
//	  
//	 entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).deleteById(emp.getId()))
//	 .withRel("delete")); // Delete
//	  
//	 entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).updateEmployeeById(emp.getId(),emp))
//	 .withRel("put")); // Put
//	  
//	 entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).updateSpecificData(emp.getId(),new HashMap<>()))
//	 .withRel("patch")); // Patch
//	     
//	 return ResponseEntity.status(HttpStatus.CREATED)
//	 .header("info", "Data saved successfully")
//	 .body(entityModel);
//	 
//	 }

	// Get all employees
	@GetMapping("/getAll")
	public ResponseEntity<List<Employee>> getAllEmployees() {
		List<Employee> employees = employeeService.getAllEmployees();
		return ResponseEntity.status(HttpStatus.OK)
							 .header("info", "Data retrieved successfully")
							 .body(employees);
	}
	// Get employee by id
	@GetMapping("/{id}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable("id") Long id){
		Employee employee = employeeService.getEmployeeById(id);
		return ResponseEntity.ok(employee);
	}

	// Delete employee by id
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteById(@PathVariable("id") Long id) {
		employeeService.deleteById(id);
		return ResponseEntity.noContent().build();
	}

	//update employee details by id 
	@PutMapping("/{id}")
	public ResponseEntity<Employee> updateEmployeeById(@PathVariable("id") Long id, @RequestBody Employee updateEmployeeDetails){
		Employee employee = employeeService.updateEmployeeById(id, updateEmployeeDetails);
		return ResponseEntity.status(HttpStatus.OK)
				.header("info", "data updated successfully")
				.body(employee);
	}
	
	//update specific employee details
	@PatchMapping("/{id}")
	public ResponseEntity<Employee> updateSpecificData(
	    @PathVariable("id") Long id, 
	    @RequestBody Map<String, Object> updateDetails){
	    Employee employee = employeeService.updateSpecificData(id, updateDetails);
	    return ResponseEntity.status(HttpStatus.OK)
	                         .header("info", "partial updation complete")
	                         .body(employee);
	}
	//for saving an array of object
	@PostMapping("/saveAll")
	public ResponseEntity<List<Employee>> saveAllEmployee(@RequestBody List<Employee> employees) {
	    List<Employee> savedEmployees = employeeService.saveAllEmployee(employees);
	    return ResponseEntity.status(HttpStatus.OK)
	                         .header("info", "all entries saved successfully")
	                         .body(savedEmployees);
	}
	// counting the number of object in database
	@GetMapping("/count")
	public ResponseEntity<Long> getEmployeeCount(){
		long employeeCount = employeeService.getEmpCount();
		return ResponseEntity.status(HttpStatus.OK)
							 .header("info", "count got successfully")
							 .body(employeeCount);
	}
	
	//delete all details of employes
	@DeleteMapping("/delete")
	public ResponseEntity<Void> deleteAllEmployee() {
	    employeeService.deleteAllEmps();
	    return ResponseEntity.noContent().build(); 
	}
//java based configuratuion get mapping 
	@Autowired
	AppInfo appInfo;
	@GetMapping("/appinfo")
	public ResponseEntity<AppInfo> appInfo(){
		return ResponseEntity.status(HttpStatus.OK)
							 .header("info", "Application info")
							 .body(appInfo);
	}
	
	// searching the employee by emailId
	@GetMapping("/searchByEmail")
	public ResponseEntity<Employee> getEmployeeByEmail(@RequestParam("email") String email){
		Employee employee = employeeService.getEmployeeByEmail(email);
		return ResponseEntity.ok(employee);
	}
	// searching the list of employees by gender
	@GetMapping("/searchByGender")
	public ResponseEntity<List<Employee>> getEmployeeByGender(@RequestParam("gender") String gender){
		List<Employee> employees = employeeService.getEmployeeByGender(gender);
		return ResponseEntity.ok(employees);
	}
	
	@GetMapping("/searchByDeptOrGender")
	public ResponseEntity<List<Employee>> getEmployeeByDeptOrGender(@RequestParam("dept") String dept, @RequestParam("gender") String gender){
		List<Employee> employees = employeeService.getEmployeeByDeptOrGender(dept, gender);
		return ResponseEntity.ok(employees);
	}
	 @GetMapping("/searchByDeptAndGender")
	    public ResponseEntity<List<Employee>> getEmployeeByDeptAndGender(
	            @RequestParam("dept") String dept,
	            @RequestParam("gender") String gender) {

	        List<Employee> employees = employeeService.getEmployeeByDeptAndGender(dept, gender);
	        return ResponseEntity.ok(employees);
	    }
	 // getting the employee greater than min salary
	 @GetMapping("/searchgreater")
	 public ResponseEntity<List<Employee>> getEmployeeBySalaryGreater(@RequestParam("minsalary") double minSalary){
			List<Employee> employees = employeeService.getEmployeeBySalaryGreater(minSalary);
			return ResponseEntity.ok(employees);
		}
	 
	 @GetMapping("/searchLessThan")
	 public ResponseEntity<List<Employee>> getEmployeeBySalaryLess(@RequestParam("maxSalary") double maxSalary){
			List<Employee> employees = employeeService.getEmployeeBySalaryLess(maxSalary);
			return ResponseEntity.ok(employees);
		}
	 @GetMapping("/searchSalaryBetween")
	 public ResponseEntity<List<Employee>> getEmployeeBySalaryBetween(@RequestParam("minSalary") double minSalary, @RequestParam("maxSalary") double maxSalary){
			List<Employee> employees = employeeService.getEmployeeBySalaryBetween(minSalary, maxSalary);
			return ResponseEntity.ok(employees);
		}
	 
}
