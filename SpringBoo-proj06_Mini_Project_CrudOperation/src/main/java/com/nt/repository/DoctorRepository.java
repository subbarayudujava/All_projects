package com.nt.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.nt.entity.DoctorDetails;


public interface DoctorRepository extends JpaRepository<DoctorDetails,Integer> {
     
	
	  @Modifying
	  
	  @Query("DELETE FROM DoctorDetails WHERE icome>=:start and icome<=:end")
	  public Integer deleteDoctorIncomeRange(Double start,Double end);
	 
}
