package com.software.emp_des.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.software.emp_des.models.Employee;
import com.software.emp_des.service.DesignationService;
import com.software.emp_des.service.EmployeeService;

@RestController
public class EmployeeController {
	
	@Autowired
	EmployeeService employeeService;
	
	@PostMapping("/employee")
	public boolean addEmployee(@RequestBody Employee employee,@RequestParam String des_id) {
		return employeeService.addEmployee(employee, des_id);
	}
	
	@GetMapping("/employee/{emp_id}")
	public Employee getEmployeeById(@PathVariable String emp_id) {
		return employeeService.getEmployeeById(emp_id);
	}
	
	@GetMapping("/employee")
	public List<Employee> getAllEmployees(){
		return employeeService.getAllEmployees();
	}
	
	@GetMapping("/employee/designation/{des_id}")
	public List<Employee> getEmployeesbyDesignation(@PathVariable String des_id){
		return employeeService.getEmployeesbyDesignation(des_id);
	}
	
	@DeleteMapping("employee/{emp_id}")
	public Employee removeEmployee(@PathVariable String emp_id) {
		return employeeService.removeEmployee(emp_id);
	}
}
