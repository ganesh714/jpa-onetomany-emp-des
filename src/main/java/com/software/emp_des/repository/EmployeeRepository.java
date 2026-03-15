package com.software.emp_des.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.software.emp_des.models.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, String>{

	public List<Employee> findByDesignation_DesId(String desId);
}
