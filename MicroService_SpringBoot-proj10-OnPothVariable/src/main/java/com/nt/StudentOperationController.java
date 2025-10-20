package com.nt;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/report")
public class StudentOperationController {
     
	@GetMapping("/save")
	public String getreportData(@RequestParam ("sno") int no
			                                ,@RequestParam("sname")String name) {
		return "student roll no:"+no+"--"+"Student Name:"+name;
	}
	
	
}
