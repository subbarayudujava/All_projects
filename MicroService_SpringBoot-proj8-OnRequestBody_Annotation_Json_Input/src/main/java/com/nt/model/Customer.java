package com.nt.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

import lombok.Data;
import lombok.ToString;
@Data
@ToString
public class Customer {

	private Integer cid;
	private String name;
	private String addr;
	private List<Company> companyList;
//	 @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
//	private LocalDate dob;
//	 @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
//	 private LocalDateTime purchasedate;
	 public String purchasedate;
	 private List<Map<String,Object>> productDetails;
	 private String getCurrentDateTime() {
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
	        return LocalDateTime.now().format(formatter);
	    }
	
}
