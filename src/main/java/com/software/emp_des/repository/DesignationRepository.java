package com.software.emp_des.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.software.emp_des.models.Designation;

@Repository
public interface DesignationRepository extends JpaRepository<Designation, String>{

}
