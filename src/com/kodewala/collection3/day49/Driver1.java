package com.kodewala.collection3.day49;

import java.util.ArrayList;
import java.util.List;

public class Driver1 {

	public static void main(String[] args) {

		List<Employee> emp = new ArrayList<Employee>();

		emp.add(new Employee(101, "Bhupendra", 90000.0));
		emp.add(new Employee(102, "Niraj", 80000.0));
		emp.add(new Employee(103, "Mayand", 70000.0));

		System.out.println(emp.toString());

	}

}
