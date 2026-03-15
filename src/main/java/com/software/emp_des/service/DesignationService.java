package com.software.emp_des.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.software.emp_des.models.Designation;
import com.software.emp_des.repository.DesignationRepository;

@Service
public class DesignationService {
	
	@Autowired
	DesignationRepository designationRepository;
	
	public boolean createDesignation(Designation designation) {
		if (designation.getDes_id() != null && isDesignationPresent(designation.getDes_id())) {
			return false;
		}
		designationRepository.save(designation);
		return true;
	}
	
	public Designation getDesignationById(String des_id) {
		return designationRepository.getReferenceById(des_id);
	}
	
	public List<Designation> getAllDesignations(){
		return designationRepository.findAll();
	}
	
	
	public boolean isDesignationPresent(String des_id) {
		return designationRepository.findById(des_id).isPresent();
	}
	
	public Designation updateDesignation(String des_id, Designation updatedDesignation) {
		if (isDesignationPresent(des_id)) {
			updatedDesignation.setDes_id(des_id);
			return designationRepository.save(updatedDesignation);
		}
		
		return null;
	}
}
