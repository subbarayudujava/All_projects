package com.nt.model;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class Company {
  private String name;
  private String city;
  private Integer strength;
}
