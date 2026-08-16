package com.search.student;

public class Driver {

	public static void main(String[] args) {

		StudentService studentService = new StudentService();
		
		studentService.getElements();
		
		studentService.addStudent();
		studentService.removeStudent();
		studentService.findStudent();
		studentService.displayStudents();
	}

}
