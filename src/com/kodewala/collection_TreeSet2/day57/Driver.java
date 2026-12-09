package com.kodewala.collection_TreeSet2.day57;

import java.util.Set;
import java.util.TreeSet;
/**
 * TreeSet is used to provide sorting order (Asc) using
 * Comparable interface and uses compareTo method().
 *  
 *  
 */
public class Driver {

	public static void main(String[] args) {

		Set<String> set = new TreeSet<String>();

		set.add("80");
		set.add("81");
		set.add("55");
		set.add("75");
		set.add("50");
		set.add("91");

		System.out.println(set);

	}

}
