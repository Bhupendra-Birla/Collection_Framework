package com.kodewala.collection_Hashset3.day54;

import java.util.HashSet;
import java.util.Set;
import com.kodewala.collection_Hashset3.day54.Employee;

public class Driver {

	public static void main(String[] args) {
		Set<Employee> emp = new HashSet<Employee>();
		
		Employee employee1 = new Employee(101, "Bhupendra", "Development");  
		// we are  create a  object using new kw then all object have different address
		// so in this scenario hashset is unable to store unique element.
		Employee employee2= new Employee(102, "Rahul", "Testing");
		Employee employee3 = new Employee(103, "Ashwin", "Devops");
		Employee employee4 = new Employee(102, "Raj", "Development");
		Employee employee5= new Employee(101, "Bhupendra", "Development");
		
		emp.add(employee1);
		emp.add(employee2);
		emp.add(employee3);
		emp.add(employee4);
		emp.add(employee5);
		
		System.out.println(emp);
		System.out.println(emp.size());
		System.out.println(emp.hashCode());
		System.out.println(emp.remove(employee5));
		System.out.println(emp);
		

	}

}
