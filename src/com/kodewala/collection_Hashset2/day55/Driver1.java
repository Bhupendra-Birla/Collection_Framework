package com.kodewala.collection_Hashset2.day55;

import java.util.HashSet;
import java.util.Set;

public class Driver1 {

	public static void main(String[] args) {

		Set<Employee> set = new HashSet<Employee>();

		Employee e1 = new Employee(101, "Bhupendra", "Development");
		Employee e2 = new Employee(102, "Niraj", "Testing");
		Employee e3 = new Employee(101, "Bhupendra", "Development");

		set.add(e1);
		set.add(e2);
		set.add(e3);
		
		System.out.println(e1.equals(e3));

		System.out.println(e1.hashCode() + " " + e2.hashCode() + " " + e3.hashCode());

		System.out.println(set.size());
	}

}
