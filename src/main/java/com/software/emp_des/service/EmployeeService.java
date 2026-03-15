package com.software.emp_des.service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.software.emp_des.models.Employee;
import com.software.emp_des.repository.EmployeeRepository;

@Service
public class EmployeeService {

	@Autowired
	EmployeeRepository employeeRepository;
	@Autowired
	DesignationService designationService;
	
	public boolean addEmployee(Employee employee,String des_id) {
		if (!isEmployeePresent(employee.getEmp_id()) && designationService.isDesignationPresent(des_id)) {
			employee.setDesignation(designationService.getDesignationById(des_id));
			employeeRepository.save(employee);
			return true;
		}
		return false;
	}
	
	public Employee getEmployeeById(String emp_id) {
		if(isEmployeePresent(emp_id)) {
			return employeeRepository.getReferenceById(emp_id);
		}
		return null;
	}
	
	public List<Employee> getAllEmployees(){
		return employeeRepository.findAll();
	}
	
//	public List<Employee> getEmployeesbyDesignation(String des_id){
//		List<Employee> allEmployees = getAllEmployees();
//		List<Employee> matchedEmployees = new ArrayList<Employee>();
//		for (Employee employee : allEmployees) {
//			if (employee.getDesignation().getDes_id().equals(des_id))
//				matchedEmployees.add(employee);
//		}
//		return matchedEmployees;
//	}
	
	public List<Employee> getEmployeesbyDesignation(String des_id){
		return employeeRepository.findByDesignation_DesId(des_id);
	}
	
	public Employee removeEmployee(String emp_id) {
		if (isEmployeePresent(emp_id)) {
			Employee employee = getEmployeeById(emp_id);
			employeeRepository.deleteById(emp_id);
			return employee;
		}
		return null;
	}
	
	public boolean isEmployeePresent(String emp_id) {
		return employeeRepository.findById(emp_id).isPresent();
	}
}
