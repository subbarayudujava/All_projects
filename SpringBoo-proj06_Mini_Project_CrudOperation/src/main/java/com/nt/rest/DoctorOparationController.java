package com.nt.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.ServiceInterface.DoctorNotFoundException;
import com.nt.ServiceInterface.IDoctorService;
import com.nt.entity.DoctorDetails;

@RestController
@RequestMapping("/doctor")
public class DoctorOparationController {

	@Autowired
	private IDoctorService doctorService;

	@PostMapping("/path")
	public ResponseEntity<String> registerDoctor(@RequestBody DoctorDetails details) {
		try {
			String result = doctorService.registerDector(details);
			return new ResponseEntity<String>(result, HttpStatus.CREATED);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			return new ResponseEntity<String>("Problem Doctor Registation", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/all")
	public ResponseEntity<List<DoctorDetails>> getAllData() throws DoctorNotFoundException {
		List<DoctorDetails> details = doctorService.getAllDoctorDetails();
		return new ResponseEntity<List<DoctorDetails>>(details, HttpStatus.OK);
	}

	@PutMapping("/update")
	public ResponseEntity<?> modifyDoctorsinfo(@RequestBody DoctorDetails details) {
		try {
			String str = doctorService.updateDoctorDetails(details);
			return new ResponseEntity<String>(str, HttpStatus.OK);
		} catch (DoctorNotFoundException e) {

			return new ResponseEntity<String>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}

	@DeleteMapping("/delete/{did}")
	public ResponseEntity<String> deleteDoctorDetails(@PathVariable Integer did) {
		try {
			String str1 = doctorService.deleteDetailsById(did);
			return new ResponseEntity<String>(str1, HttpStatus.OK);
		} catch (DoctorNotFoundException e) {
			return new ResponseEntity<String>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);

		}

	}

	@DeleteMapping("/deleteall/{start}/{end}")
	public ResponseEntity<String> deleteDoctorDetails(@PathVariable Double start, @PathVariable double end) {
		try {
			String income = doctorService.deleteDoctorIncomeRange(start, end);
			return new ResponseEntity<String>(income, HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<String>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);

		}
	}// method

	@PatchMapping("/increese/{did}/{percentage}")
	public ResponseEntity<String> updateHikeSalary(@PathVariable Integer did, @PathVariable(required = false) Double percentage) {

		try {
			String income = doctorService.hikeDoctorIncomeByPercentage(did, percentage);
			return new ResponseEntity<String>(income, HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<String>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);

		}
	}
}
