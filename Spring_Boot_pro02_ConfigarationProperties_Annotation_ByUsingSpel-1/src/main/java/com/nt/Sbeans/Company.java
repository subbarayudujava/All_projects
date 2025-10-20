package com.nt.Sbeans;

import lombok.Data;

//@Component("company")
@Data
//@ToString
//@ConfigurationProperties(prefix = "org.nit")
public class Company {
	
	private String name;
	private String addr;
	private Long pincode;
	private Long phoneNo;
	

}
