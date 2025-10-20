package com.nt;

import java.time.LocalDateTime;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@SpringBootApplication
public class SpringBootWishMessageGenerateApplication {

    @Bean(name = "idt")
    public LocalDateTime createDate() {
        System.out.println("SpringBootWishMessageGenerateApplication.createDate()");
        return LocalDateTime.now();
    }
    public static void main(String[] args) {
        ApplicationContext ctx = SpringApplication.run(SpringBootWishMessageGenerateApplication.class, args);

        // Fetch the WishMeassage bean
        WishMeassage message = ctx.getBean("jwt", WishMeassage.class);
            String str=message.showWishMeassageGenarate("Subbaeayudu");
            System.out.println("result:"+str);
        
    }
}