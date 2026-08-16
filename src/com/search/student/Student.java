package com.search.student;

public class Student {

	private String id;
	private String name;
	private int marks;
	
	public Student(String id, String name, int marks) {
		super();
		this.id = id;
		this.name = name;
		this.marks = marks;
	}
	
	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public int getMarks() {
		return marks;
	}
	public void display()
	{
		System.out.println("ID - "+getId()+" : Name - "+getName()+" : Mark - "+getMarks());
	}

	@Override
	public String toString() {
		return "id - " + id + " : name - " + name + " : marks - " + marks+"\n";
	}
	
}
