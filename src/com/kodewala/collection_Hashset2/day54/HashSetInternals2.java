package com.kodewala.collection_Hashset2.day54;

import java.util.HashSet;
import java.util.Set;

import com.kodewala.collection3.day49.Employee;

public class HashSetInternals2 {

	public static void main(String[] args) {
		
//		Set<String> set = new HashSet<String>();
		Set<Employee> set = new HashSet<Employee>();
		
		Employee emp1 = new Employee(101, "Bhupendra", 79000);
		Employee emp2 = new Employee(102, "Niraj", 73000);
		Employee emp3 = new Employee(103, "Lalit", 72000);
		Employee emp4 = new Employee(104, "Ashwin", 71000);
		Employee emp5 = new Employee(105, "Rahul", 70000);
		
		System.out.println(emp1);
		
		

	}

}
