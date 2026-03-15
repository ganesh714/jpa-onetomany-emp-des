package com.software.emp_des.models;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Designation {

	@Id
	private String des_id;
	private String des_name;
	
	@OneToMany(mappedBy = "designation")
	private List<Employee> employees;
	
	public Designation() {}

	public Designation(String des_id, String des_name, List<Employee> employees) {
		super();
		this.des_id = des_id;
		this.des_name = des_name;
		this.employees = employees;
	}

	public String getDes_id() {
		return des_id;
	}

	public void setDes_id(String des_id) {
		this.des_id = des_id;
	}

	public String getDes_name() {
		return des_name;
	}

	public void setDes_name(String des_name) {
		this.des_name = des_name;
	}

	public List<Employee> getEmployees() {
		return employees;
	}

	public void setEmployees(List<Employee> employees) {
		this.employees = employees;
	}
}
