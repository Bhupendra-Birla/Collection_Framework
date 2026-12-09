package com.kodewala.collection_TreeSet1.day57;

import java.util.Set;
import java.util.TreeSet;

/**
 * TreeSet  --> uniqueness + Sorting order
 * internally uses Comparable interface ---> CompareTo ()--> using ASCII values it is compare the values
 * null is not allowed.
 */
public class Driver {

	public static void main(String[] args) {
		
		Set<String> set = new TreeSet<String>();
		
		set.add("Bangalore");   //B --> 66
		set.add("Delhi"); // D ---> 68 using compareTo method  66 , 68 which is smaller
		                     //66 is smaller so first sort element is "Bangalore";
		set.add("Ahm");
		set.add("Pune");
		set.add("Bangalore");
		set.add("Pune");
		
		
		System.out.println(set);
	}

}
