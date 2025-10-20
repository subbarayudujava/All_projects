package com.nt.config;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity//makes normal  @Configuration class as security @Configuration class 
public class WebConfig extends WebSecurityConfigurerAdapter{
	@Autowired
	private DataSource source;
	@Override
	public void configure(AuthenticationManagerBuilder auth)throws Exception{
		
		//create Inmemory database given authentication info provider 
		
		/*auth.inMemoryAuthentication().withUser("subbu").password("{noop}rani").roles("CLERK");
		auth.inMemoryAuthentication().withUser("ramesh").password("{noop}hyd").roles("MANAGER");
		auth.inMemoryAuthentication().withUser("Suresh").password("{noop}delhi").roles("MANAGER","CLERK");*///here noop means no operationEncoder Encrypted  password
		
		
		/*$2a$10$brvYCOsZ0irhHlj4Mpz6Tukfxq7GC7tuUz1QWpiXg3LnbVRknhYD6
	      $2a$10$Oqq6ZG1UadQWp5tr2DVPO.sSwkLNaIp7bKA95nPxkSqyTVmoNRwaS
	      $2a$10$Jg9SjOrvPtCvtcQLX/Hg8uUUj.9dMtCvO5MapL0s91MNAtIgi.d4i*/
		
		
		
		/*auth.inMemoryAuthentication().passwordEncoder(new BCryptPasswordEncoder()).withUser("subbu").password("$2a$10$brvYCOsZ0irhHlj4Mpz6Tukfxq7GC7tuUz1QWpiXg3LnbVRknhYD6").roles("CLERK");
		auth.inMemoryAuthentication().passwordEncoder(new BCryptPasswordEncoder()).withUser("ramesh").password("$2a$10$Oqq6ZG1UadQWp5tr2DVPO.sSwkLNaIp7bKA95nPxkSqyTVmoNRwaS\r\n"+ "").roles("MANAGER");
		auth.inMemoryAuthentication().passwordEncoder(new BCryptPasswordEncoder()).withUser("suresh").password("$2a$10$Jg9SjOrvPtCvtcQLX/Hg8uUUj.9dMtCvO5MapL0s91MNAtIgi.d4i").roles("MANAGER","CLERK");
		*/
		auth.jdbcAuthentication().dataSource(source).passwordEncoder(new BCryptPasswordEncoder())
		.usersByUsernameQuery("SELECT UNAME,PWD,STATUS FROM USERS WHERE UNAME=?")//FOR AUTHONTICATION 
		.authoritiesByUsernameQuery("SELECT UNAME,ROLE FROM USER_ROLES WHERE UNAME=?");//FOR AUTHORIZATION
	}
	
	@Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/").permitAll()
                .requestMatchers("/offers").authenticated()
                .requestMatchers("/balance").hasAnyRole("CLERK", "MANAGER")
                .requestMatchers("/loan").hasRole("MANAGER")
                .anyRequest().authenticated()
            )
            .formLogin()
            .and()
            .rememberMe()
            .and()
            .logout()
            .and()
            .exceptionHandling().accessDeniedPage("/denied")
            .and()
            .sessionManagement()
            .maximumSessions(2)
            .maxSessionsPreventsLogin(true);

        return http.build();
    }
	@Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
	
}
