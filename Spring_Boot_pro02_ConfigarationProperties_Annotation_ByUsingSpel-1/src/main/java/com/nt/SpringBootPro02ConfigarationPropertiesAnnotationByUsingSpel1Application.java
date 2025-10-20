package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Profile;

import com.nt.Sbeans.Employee;
//@Profile({"uat","dev"})
@SpringBootApplication
public class SpringBootPro02ConfigarationPropertiesAnnotationByUsingSpel1Application {

	public static void main(String[] args) {
		ApplicationContext ctx = SpringApplication
				.run(SpringBootPro02ConfigarationPropertiesAnnotationByUsingSpel1Application.class, args);
		//Company company = ctx.getBean("company", Company.class);
		Employee company=ctx.getBean("emp",Employee.class);
		System.out.println("CompanyEmployee Details:"+company);
		((ConfigurableApplicationContext) ctx).close();
	}

}
