package com.nt.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
@EnableWebSecurity//makes normal  @Configuration class as security @Configuration class 
public class WebConfig extends WebSecurityConfigurerAdapter{
	@Override
	public void configure(AuthenticationManagerBuilder auth)throws Exception{
		
		//create Inmemory database given authentication info provider 
		
		/*auth.inMemoryAuthentication().withUser("subbu").password("{noop}rani").roles("CLERK");
		auth.inMemoryAuthentication().withUser("ramesh").password("{noop}hyd").roles("MANAGER");
		auth.inMemoryAuthentication().withUser("Suresh").password("{noop}delhi").roles("MANAGER","CLERK");*///here noop means no operationEncoder Encrypted  password
		
		
		/*$2a$10$brvYCOsZ0irhHlj4Mpz6Tukfxq7GC7tuUz1QWpiXg3LnbVRknhYD6
	      $2a$10$Oqq6ZG1UadQWp5tr2DVPO.sSwkLNaIp7bKA95nPxkSqyTVmoNRwaS
	      $2a$10$Jg9SjOrvPtCvtcQLX/Hg8uUUj.9dMtCvO5MapL0s91MNAtIgi.d4i*/
		
		
		
		auth.inMemoryAuthentication().passwordEncoder(new BCryptPasswordEncoder()).withUser("subbu").password("$2a$10$brvYCOsZ0irhHlj4Mpz6Tukfxq7GC7tuUz1QWpiXg3LnbVRknhYD6").roles("CLERK");
		auth.inMemoryAuthentication().passwordEncoder(new BCryptPasswordEncoder()).withUser("ramesh").password("$2a$10$Oqq6ZG1UadQWp5tr2DVPO.sSwkLNaIp7bKA95nPxkSqyTVmoNRwaS").roles("MANAGER");
		auth.inMemoryAuthentication().passwordEncoder(new BCryptPasswordEncoder()).withUser("suresh").password("$2a$10$Jg9SjOrvPtCvtcQLX/Hg8uUUj.9dMtCvO5MapL0s91MNAtIgi.d4i").roles("MANAGER","CLERK");
	}
	
	@Override
	public void configure(HttpSecurity http) throws Exception {
		http.authorizeRequests().antMatchers("/").permitAll().antMatchers("/offers").authenticated().
        antMatchers("/balance").hasAnyRole("CLERk","Manager").
        antMatchers("/loan").hasRole("manager").
        anyRequest().authenticated().
        
        and().formLogin().
        and().rememberMe().//if you are login already on browser again same url whenever i use another browser then dont ask uername password 
        and().logout()
        //and().httpBasic().//enable Basic Authentication -make the browser generate dilage box asking the user name password
        
        .and().exceptionHandling().accessDeniedPage("/denied")
        .and().sessionManagement().maximumSessions(2).maxSessionsPreventsLogin(true);
		//one subscriber at a time hoe many user are login like amazon prime login 5  
	}
	
}
