package com.neotech.lesson30;

import java.util.HashSet;
import java.util.Set;

public class Homework {

	
	public static void main(String[] args) {
		
		Set<Student> students = new HashSet<>();
		
		Student s1 = new Student("Cem", 1);
		students.add(s1);
		students.add(new Student("Halil", 2));
		students.add(new Student("Ozzy", 3));
		
		for(Student student : students) {
			System.out.println(student.getName());
		}
	}
}


class Student{
	private String name;
	private int studentID;
	
	public Student(String name, int studentID) {
		this.name = name;
		this.studentID = studentID;
	}
	
	
	public String getName() {
		return this.name;
	}
	public int getStudentID(){
		return this.studentID;
	}
	public void setName(String name) {
		this.name = name;
	}
}