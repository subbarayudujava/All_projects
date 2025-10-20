package com.nt.model;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Set;

import lombok.Data;
import lombok.NoArgsConstructor;
@Data
//@AllArgsConstructor
@NoArgsConstructor
public class Customer {
	private Integer cno;
	private String cname;
	private String caddr;
	private Double billAmount;
	private String[] Favcolors;
	private List<String> nickName;
	private Set<Long> PhoneNumbers;
	private Map<String,Long> IdDetails;
	//Has-A property
	private Company parenClass;
	private LocalDateTime dop;
    private Boolean married;
	public Customer(Integer cno, String cname, String caddr, Double billAmount, String[] favcolors,
			List<String> nickName, Set<Long> phoneNumbers, Map<String, Long> idDetails, Company parenClass,
			LocalDateTime dop, Boolean married) {
		super();
		this.cno = cno;
		this.cname = cname;
		this.caddr = caddr;
		this.billAmount = billAmount;
		Favcolors = favcolors;
		this.nickName = nickName;
		PhoneNumbers = phoneNumbers;
		IdDetails = idDetails;
		this.parenClass = parenClass;
		this.dop = dop;
		this.married = married;
	}
    
}
