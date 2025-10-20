package com.nt.test;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PassWordEncoderTest {

	public static void main(String[] args) {
		BCryptPasswordEncoder code= new  BCryptPasswordEncoder();
		String str=code.encode("subbu");
		String str1=code.encode("hyd");
		String str2=code.encode("delhi");
		
		System.out.println(str);
		System.out.println(str1);
		System.out.println(str2);

	}
}
