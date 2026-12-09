package com.kodewala.collection_TreeSet1.day57;

import java.util.Set;
import java.util.TreeSet;

class Employee implements Comparable<Employee> {

	@Override
	public int compareTo(Employee o) {
		
		return -1;
	}
}

public class Driver1 {

	public static void main(String[] args) {

//		Set<String> set = new TreeSet<String>();
//
//		set.add("hyd");          first < second === -1
		                        //second < first == +1
		                     //
//		set.add("blr");
//		set.add("pune");
//		set.add("pune");
//		set.add("ahm");
//		
//		System.out.println(set.size());
//		System.out.println(set);

		Set<Employee> set = new TreeSet<Employee>();

		set.add(new Employee());
		set.add(new Employee());
		set.add(new Employee());

		System.out.println(set.size());
//		System.out.println(set);
	}

}
