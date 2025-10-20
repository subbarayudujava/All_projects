package com.nt.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;

@Data

public class Customer {
	private Integer cid;
	private String name;
	private String cAddr;
	private List<Company> companies;
	@JsonFormat(pattern = "yyyy-mm-dd")
	private LocalDate dao;
	@JsonFormat(pattern = "yyyy-mm-dd:hh:mm:ss")
	private LocalDateTime PurcheseDateTime;
	private List<Map<String, Long>> prodectDetails;

}
