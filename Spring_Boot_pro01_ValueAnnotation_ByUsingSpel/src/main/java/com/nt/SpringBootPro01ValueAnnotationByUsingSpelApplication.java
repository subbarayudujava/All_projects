package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.Sbeans.Hotel;

@SpringBootApplication
public class SpringBootPro01ValueAnnotationByUsingSpelApplication {

	public static void main(String[] args) {
		ApplicationContext ctx = SpringApplication.run(SpringBootPro01ValueAnnotationByUsingSpelApplication.class,
				args);
       Hotel hotel=ctx.getBean("hotel",Hotel.class);
       System.out.println("Hotel Details:"+hotel);
       ((ConfigurableApplicationContext) ctx).close();
	}

}
