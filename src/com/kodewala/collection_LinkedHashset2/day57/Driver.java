package com.kodewala.collection_LinkedHashset2.day57;

import java.util.LinkedHashSet;
import java.util.Set;

public class Driver {

	public static void main(String[] args) {
		
		Set<String> set = new LinkedHashSet<String>();
		set.add("BLR");
		set.add("MUM");
		set.add("AHM");
		set.add("GGN");
		set.add("PUNE");
		set.add("BLR");
		set.add("MUM");
		
		System.out.println(set);

	}

}
