package com.nt.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/all")
public class ActorOperationController {

	
	@GetMapping("/wish/{id}/{name}")
	  public ResponseEntity<String> showWishMeassage(@PathVariable Integer id,@PathVariable String name){
           
		return  new ResponseEntity<String>("Good Evening"+id+"......"+name,HttpStatus.OK);
		  
	  }
}
