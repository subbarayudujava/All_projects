package com.nt;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/report")
public class StudentOperationController {
     
	@GetMapping("/save/{sno}/{sname}")
	public String getreportData(@PathVariable int sno
			                                , @PathVariable String sname) {
		return "student roll no:"+sno+"--"+"Student Name:"+sname;
	}
	
	
}
