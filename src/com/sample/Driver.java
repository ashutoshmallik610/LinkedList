package com.sample;

import java.util.LinkedList;

public class Driver {

	public static void main(String[] args) {

		LinkedList<String> cities = new LinkedList<String>();
		
		cities.add("BLR");
		
		System.out.println("BLR".hashCode());
		
		cities.add("CHE");
		cities.add("HYD");
		cities.add("DEL");
		cities.add("MUM");
		cities.add("DEL");
		
		System.out.println(cities);
		
		System.out.println(cities.get(2));
		
	}

}
