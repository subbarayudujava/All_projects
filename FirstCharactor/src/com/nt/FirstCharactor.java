package com.nt;

import java.util.LinkedHashMap;
import java.util.Map;

public class FirstCharactor {

	public static char findFirstchar(String str) {
		Map<Character, Integer> charCountMap = new LinkedHashMap<>();
		for (char c : str.toCharArray()) {
			charCountMap.put(c, charCountMap.getOrDefault(c, 0) + 1);
		}
		for (Map.Entry<Character, Integer> entry : charCountMap.entrySet()) {
			if (entry.getValue() == 1) {
				return entry.getKey();
			}
		}
		return '\0';
	}

	public static void main(String[] args) {
		String[] words = { "array", "apple", "rat" };
		for (String word1 : words) {
			char result = findFirstchar(word1);
			System.out.println(result != '\0' ? result : "no Non-repeted charactor");
		}
	}

}

//Write a program to find first non-repeating character from a input string
//Ex:
//Input : { "array", "apple", "rat"}
//Output: y,a,r