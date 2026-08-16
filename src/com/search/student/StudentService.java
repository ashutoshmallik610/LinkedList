package com.search.student;

import java.util.LinkedList;
public class StudentService {
	
	LinkedList<Student> list = new LinkedList<Student>();
	
	public void getElements() {

	    list.add(new Student("WERTGHYJ", "Rahul", 90));
	    list.add(new Student("RJHGFDPL", "Rakesh", 91));
	    list.add(new Student("JFDFGHJH", "Soumya", 93));
	    list.add(new Student("IUYTREER", "Vikas", 90));
	    list.add(new Student("PLKMNJKI", "Abhijit", 99));
	    list.add(new Student("ASDFGHLK", "Chinmay", 97));
	}
	public void addStudent()
	{	
		list.add(new Student("POIUYUIO", "Balia", 99));
		
		System.out.println(list);
	}
	public void removeStudent()
	{	
		list.remove(1);
		System.out.println(list);
	}
	
	public void findStudent()
	{
		
		for(Student s : list)
		{
			if(s.getId().equals("ASDFGHLK"))
			{
				System.out.print("Student details : ");
				s.display();
			}
		}
	}
	public void displayStudents()
	{
		System.out.println();
		for(Student s : list)
		{
			s.display();
		}
	}
}
