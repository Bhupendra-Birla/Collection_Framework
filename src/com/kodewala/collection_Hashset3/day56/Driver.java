package com.kodewala.collection_Hashset3.day56;

import java.util.HashSet;

/**
 * Treeify/ Treefication
 * 
 * at particular index  (assume 3rd index) multiple collisions /more than 8 element occur.if when we insert 9 th element 
 * internally it will convert from linkedlist into balanced Tree because
 * balance tree acheive O(LogN) t/c for searching an elements.
 */
public class Driver {

	public static void main(String[] args) {
		HashSet<Employee> set = new HashSet<Employee>(64);

		Employee e1 = new Employee(101, "Bhupendra", "Development");
		Employee e2 = new Employee(102, "Niraj", "DevOps");
		Employee e3 = new Employee(103, "Bhupendra", "Development");
		Employee e4 = new Employee(104, "Bhupendra", "Development");
		Employee e5 = new Employee(105, "Niraj", "DevOps");
		Employee e6 = new Employee(106, "Bhupendra", "Development");
		Employee e7 = new Employee(107, "Bhupendra", "Development");
		Employee e8 = new Employee(108, "Niraj", "DevOps");

		Employee e9 = new Employee(109, "Bhupendra", "Development");

		set.add(e1);
		set.add(e2);
		set.add(e3);
		set.add(e4);
		set.add(e5);
		set.add(e6);
		set.add(e7);
		set.add(e8);
		System.out.println(set);
		set.add(e9);
		System.out.println(set);

		set.remove(e9);
		set.remove(e8);
		set.remove(e7);
		set.remove(e6);
		set.remove(e5);
		set.remove(e4);
		set.remove(e3);
		set.remove(e2);
		

		System.out.println(set);

		System.out.println(e1.hashCode() + " " + e2.hashCode() + " " + e3.hashCode());

	}

}
