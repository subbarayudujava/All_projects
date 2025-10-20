package com.nt.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.service.IPurchaseserviceI;

@Component
public class SpringBootMailTestRunner implements CommandLineRunner {

	@Autowired
	private IPurchaseserviceI purchaseservice;

	@Override
	public void run(String... args) throws Exception {
		try {
		String result=purchaseservice.shoping(new String[] {"shirt","pant","belt"},
				                              new double[] {400,500,280},
				                      new String[] {"janapatisubbarayudu2023@gmail.com","subbarayudustylish@gmail.com",
				            
				                    "subbarayudujana65@gmail.com","subbarayudujava12@gmail.com"});
		
		System.out.println(result);
		}catch (Exception e) {
			e.printStackTrace();
		}
		
	}

}
