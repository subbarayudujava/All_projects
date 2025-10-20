package com.nt.ServiceInterface;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.nt.entity.DoctorDetails;
import com.nt.repository.DoctorRepository;

@Service("doctorService")
public class DoctorSeviceImp implements IDoctorService {
	@Autowired
	private DoctorRepository repository;

	@Override
	public String registerDector(DoctorDetails details) {
		int idval = repository.save(details).getDid();
		return "Dector Details is saves" + idval;
	}

	/*
	 * @Override public List<DoctorDetails> getAllDoctorDetails() { return
	 * repository.findAll(); }
	 */
	// Alphabetac Order values come
	@Override
	public List<DoctorDetails> getAllDoctorDetails() {
		List<DoctorDetails> list = repository.findAll();
		// list.sort((d1, d2) -> d1.getDname().compareTo(d2.getDname()));
		return list;
	}

	@Override
	public String updateDoctorDetails(DoctorDetails details) throws DoctorNotFoundException {
		Optional<DoctorDetails> doc = repository.findById(details.getDid());
		if (doc.isPresent()) {
			repository.save(details);
			return details.getDid() + "Doctor Details are updated";
		} else {
			throw new DoctorNotFoundException(details.getDid() + "Doc not found");
		}
	}

	@Override
	public String deleteDetailsById(Integer did) throws DoctorNotFoundException {
		Optional<DoctorDetails> doc = repository.findById(did);
		if (doc.isPresent()) {
			repository.deleteById(did);
			return did + " Delete Doctor data_ it means These doctor was working";
		} else {
			throw new DoctorNotFoundException(did + "Doc not found");

		}
	}

	@Override
	@Transactional(propagation = Propagation.REQUIRED)
	public String deleteDoctorIncomeRange(Double start, Double end) {
		Integer count = repository.deleteDoctorIncomeRange(start, end);
		return  "Count no.of Doctor Details is deleted::"+count ;
	}
	@Override
	public String hikeDoctorIncomeByPercentage(Integer did, Double percentage)throws DoctorNotFoundException {
		  Optional<DoctorDetails> income = repository.findById(did);
		  if(income.isPresent()) {
			  DoctorDetails details=income.get();
			  details.setIcome(details.getIcome()+details.getIcome()*percentage/100.0);
			  repository.save(details);
			  return "Doctor Income is increse"+details.getIcome();
			  
		  }else {
				throw new DoctorNotFoundException(did + "Doc not found");
 
		  }
	}
}
