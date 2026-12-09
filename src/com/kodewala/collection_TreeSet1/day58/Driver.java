package com.kodewala.collection_TreeSet1.day58;

import java.util.Set;
import java.util.TreeSet;

public class Driver {

	public static void main(String[] args) {
		
		Set<Student> students = new TreeSet<Student>();
		
		Student s1 = new Student("s101","Bhupendra");
		Student s2 = new Student("s102","Niraj");
		Student s3 = new Student("s103","Akshat");
		Student s4 = new Student("s101","Bhupendra");
	
		students.add(s1);
		students.add(s2);
		students.add(s3);
		students.add(s4);
		
		System.out.println(students);

	}

}
