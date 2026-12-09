package com.kodewala.collection_Hashset3.day55;

import java.util.HashSet;
import java.util.Set;

public class Driver {
/**
 * Hashset --> unordered + maintain uniqueness.
 * 
 */
	public static void main(String[] args) {
		
		Student s1 = new Student(101, "Bhupendra", "JRTP");
		Student s2 = new Student(102, "Akshat", "Core Java");
		Student s3 = new Student(103, "Niraj", "SBMS");
		Student s4 = new Student(101, "Bhupendra", "JRTP");
		Student s5 = new Student(101, "Bhupendra", "JRTP");
		Student s6 = new Student(104, "Akshat", "Core Java");
		
		Set<Student> set = new HashSet<Student>();
		set.add(s1);
		set.add(s2);
		set.add(s3);
		set.add(s4);
		
		System.out.println(s1.equals(s4));
//		System.out.println(s2.equals(s5));
		
		System.out.println(s1.hashCode()+" "+ s4.hashCode());
		
		System.out.println(set.size());
		
		System.out.println(set);

	}

}
