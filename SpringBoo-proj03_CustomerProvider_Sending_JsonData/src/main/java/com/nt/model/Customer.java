package com.nt.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Customer {
	private Integer cno;
	private String cname;
	private String addr;
	private Double billAmount;

}
