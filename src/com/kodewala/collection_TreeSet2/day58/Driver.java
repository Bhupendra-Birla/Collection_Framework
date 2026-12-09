package com.kodewala.collection_TreeSet2.day58;

import java.util.Set;
import java.util.TreeSet;

public class Driver{

	public static void main(String[] args) {
		
		Set<EmployeeSortingBySalary> set = new TreeSet<EmployeeSortingBySalary>();
		
//		EmployeeSortingBySalary e1 = new EmployeeSortingBySalary(101, "Bhupendra", 80000.00);
		EmployeeSortingBySalary e2 = new EmployeeSortingBySalary(102, "Niraj", 70000.00);
		EmployeeSortingBySalary e3 = new EmployeeSortingBySalary(103, "Akshat", 81000.00);
		EmployeeSortingBySalary e4 = new EmployeeSortingBySalary(101, "Bhupedra", 75000.00);
		
//		set.add(e1);
		set.add(e2);
		set.add(e3);
		set.add(e4);
		
		System.out.println(set);

	}

}
