package com.nt.sBeans;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;
import lombok.ToString;

@Component
@ConfigurationProperties(prefix = "info.app")
@Data
@ToString
public class Projrctnfo {
   public String name;
   public String vendor;
   public int size;
}
