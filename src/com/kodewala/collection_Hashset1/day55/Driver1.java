package com.kodewala.collection_Hashset1.day55;

import java.util.HashSet;
import java.util.Set;

public class Driver1 {
	public static void main(String[] args) {

		Set<Employee> set = new HashSet<Employee>();

		Employee e1 = new Employee("Rakeeb");
		Employee e2 = new Employee("Rakeeb");

		System.out.println(e1.equals(e2)); // false ==

		set.add(e1); // e1 and e2 has different hashcode
		set.add(e2);

		System.out.println(e1.hashCode() + " " + e2.hashCode());
		System.out.println(set.size());
	}
}

class Employee {

	String name;

	public Employee(String name) {
		super();
		this.name = name;
	}

	@Override
	public boolean equals(Object e2) {

		Employee emp2 = (Employee) e2;
		boolean result = emp2.name.equals(this.name);

		return result;

	}

	@Override

	public int hashCode() {

		int hash = this.name.hashCode();

		return hash;
	}

}