package com.demo.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Testing {
	
			
			public static void main(String[] args) {
			    int[] input = {1,7,3,6,5,6};  //28 
			    int totalSum = 0;
			    int leftSum = 0;  // 11
			    for(int a: input) {
			    	totalSum+=a;
			    }
			    
			    for(int i=0; i<input.length; i++) {
			    	if(leftSum == totalSum- leftSum - input[i]) {
			    		System.out.print(i);
			    	}
			    	leftSum+=input[i];
			    	
			    }
			    
			    String[] s = {"naman singh", "aman singh", "rohit sharma"};
			    
			    List<String> asList = Arrays.asList(s);
           Map<String,Long> collect = asList.stream().map(i-> i.split(" ")[1]).collect(Collectors.groupingBy(a-> a, Collectors.counting()));

			    System.out.println(collect);
			    
			    String inputString = "ssssaaa";
			    char[] charArray = inputString.toCharArray();
			    ArrayList<Character> arrayList = new ArrayList<>();
			    for(char c: charArray) {
			    	
			    }
			    
			    List<Integer> charList = Arrays.asList(s.length);
			    
			    
			    
			
			}
			        
			    
			}

