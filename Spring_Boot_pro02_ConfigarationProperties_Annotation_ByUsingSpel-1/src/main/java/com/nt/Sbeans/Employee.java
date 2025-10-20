package com.nt.Sbeans;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component("emp")
@Data
@ConfigurationProperties(prefix = "emp.nt")
public class Employee {

	private Integer eId;
	private String ename;

	private String favcolors;
	private List<String> nickName;
	private Set<Long> phoneNumbers;
	private Map<String, Object> idCards;
	
	private Company company;

}
