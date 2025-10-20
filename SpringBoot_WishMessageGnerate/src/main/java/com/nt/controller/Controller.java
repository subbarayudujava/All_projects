package com.nt.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
     @Value("$(spring.messages)")
     private String meassage;
     
     
     @GetMapping("/hello")
     public String generate() {
    	 return meassage;
     }
}
