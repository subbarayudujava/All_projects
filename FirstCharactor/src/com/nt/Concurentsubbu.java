package com.nt;

import java.util.concurrent.ConcurrentHashMap;

public class Concurentsubbu {

	public static void main(String[] args) {
		ConcurrentHashMap m=new ConcurrentHashMap();
		m.put(101,"A");
		m.put(102, "B");
		m.putIfAbsent(103, "c");
		m.putIfAbsent(101,"d");
		m.remove(101, "d");
		m.replace(101, "A", "a");
		m.replace(102, "b");
		System.out.println(m);

	}

}
