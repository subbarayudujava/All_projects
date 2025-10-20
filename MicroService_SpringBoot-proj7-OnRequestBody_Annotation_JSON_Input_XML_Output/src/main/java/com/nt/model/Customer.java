package com.nt.model;

import java.util.List;
import java.util.Map;
import java.util.Set;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class Customer {
	
	private Integer cid;
	private String cName;
	private double billAount;
	private List<String> favColors;
	private Set<Long> contracrNo;
	private Map<String,Long> idDetails;
	private Addrace add;

}




