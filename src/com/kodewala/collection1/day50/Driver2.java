package com.kodewala.collection1.day50;

import java.util.ArrayList;
/**
 * what is continuous memory location ?
 *---> elements are sit next to each other.
 */

public class Driver2 {

	public static void main(String[] args) {
		ArrayList<String> cities = new ArrayList<String>();
		
		cities.add("Bangalore");
		cities.add("hyd");
		cities.add("chennai");
		cities.add("pune");
		cities.add("indore");
		cities.add("ahm");
		cities.add("mumbai");
		cities.add("delhi");
		cities.add("gudgoan");
		cities.add("surat");
		
		System.out.println(cities);
		//new element is added in index no 3 remaining all the elements
		//shifted towards right side.
		cities.add(3,"noida");
		
		
		
		System.out.println(cities);
		System.out.println(cities.get(7));
	}

}
