package com.nt.ServiceInterface;

import java.util.List;

import org.springframework.aop.ThrowsAdvice;

import com.nt.entity.DoctorDetails;

public interface IDoctorService {
	
	public String registerDector(DoctorDetails details);

	public List<DoctorDetails> getAllDoctorDetails() throws DoctorNotFoundException;
 
	public String updateDoctorDetails(DoctorDetails details ) throws DoctorNotFoundException;
	
	public String deleteDetailsById(Integer did) throws DoctorNotFoundException;
	
	public String deleteDoctorIncomeRange(Double start,Double end);
	
	public String hikeDoctorIncomeByPercentage(Integer did,Double percentage)throws DoctorNotFoundException;

}
