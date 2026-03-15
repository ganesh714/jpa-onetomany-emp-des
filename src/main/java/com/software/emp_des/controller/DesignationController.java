package com.software.emp_des.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.software.emp_des.models.Designation;
import com.software.emp_des.service.DesignationService;

@CrossOrigin("*")
@RestController
public class DesignationController {

	@Autowired
	DesignationService designationService;
	
	@PostMapping("/designation")
	public boolean createDesignation(@RequestBody Designation designation) {
		return designationService.createDesignation(designation);
	}
	
	@GetMapping("/designation/{des_id}")
	public Designation getDesignationById(String des_id) {
		return designationService.getDesignationById(des_id);
	}
	
	@GetMapping("/designation")
	public List<Designation> getAllDesignations(){
		return designationService.getAllDesignations();
	}
}
