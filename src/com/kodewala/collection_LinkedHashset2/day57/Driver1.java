package com.kodewala.collection_LinkedHashset2.day57;

import java.util.LinkedHashSet;
import java.util.Set;
/**
 * LinkedHashSet is used to store only unique elements.
 * LinkedHashSet is used to follow the Insertion Order.
 */
public class Driver1 {

	public static void main(String[] args) {
		
		Set<String> set = new LinkedHashSet<String>();
		
		set.add("80");
		set.add("50");
		set.add("81");
		set.add("55");
		set.add("75");
		set.add("91");
		
		System.out.println(set);

	}

}
