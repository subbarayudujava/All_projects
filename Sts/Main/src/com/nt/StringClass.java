package com.nt;

import java.util.HashMap;
import java.util.Map;

public class StringClass {
	public static void main(String[] args) {

		String str = "abc,ccc,urst,abc";
		String[] words = str.split(",");
		Map<String, Integer> map = new HashMap<>();
		for (String word11 : words) {
			map.put(word11, map.getOrDefault(word11, 0) + 1);
		}
		System.out.println("wordCount wordsare:");
		for (Map.Entry<String, Integer> entry : map.entrySet()) {
			if (entry.getValue() > 1) {
				System.out.println(entry.getKey());;
			}
		}
	}
}
