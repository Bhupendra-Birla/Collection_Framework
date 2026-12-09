package com.kodewala.collection_LinkedHashset1.day57;

import java.util.LinkedHashSet;
import java.util.Set;

/**
 * LinkedHashset is used for maintaining the insertion order. So one extra Common list
 * are maintain for all the elements to follow the insertion order.
 * 
 * 1. for maintaining insertion order linkedHashset uses doubly linkedList.
 *  
 */
public class Driver {

	public static void main(String[] args) {
		Set<String> set = new LinkedHashSet<String>();

		set.add("BLR");
		set.add("DELHI");
		set.add("CH");
		set.add("GGN");
		set.add("AHM");
		set.add("PUNE");
		set.add("BLR");
		set.add("DELHI");

		System.out.println(set);
	}

}
