package com.print.fisrt.last;

import java.util.LinkedList;

public class Driver {

	public static void main(String[] args) {
		
		Driver driver = new Driver();
		
		LinkedList<String> cities = driver.getElements();
		
		System.out.println(cities);
		
		System.out.println(cities.getFirst());
		
		System.out.println(cities.getLast());
		
		System.out.println(cities.get(2));
		
	}
	public LinkedList<String> getElements()
	{
		LinkedList<String> list = new LinkedList<String>();
		
		list.add("Bangalore");
		list.add("Chennai");
		list.add("Hyderabad");
		list.add("Delhi");
		list.add("Mumbai");
		
		return list;
	}
}
