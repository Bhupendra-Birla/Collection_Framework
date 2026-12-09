package com.kodewala.collection_Hashset1.day55;

import java.util.HashSet;
import java.util.Set;

/**
 *  ## hashSet works on Object##  <-------- remember it.
 * 1. ReSizing --> capacity has been increased from 16 to 32. ex. initial
 * capacity is 16 and load factor is 0.75 by default Threshold is == 12 only we
 * are storing 12 elements if we add 13 th element then threshold is exceeded
 * and capacity become 32
 *  2. ReHashing --> recalculating the bucket index of an
 * existing element and moving form one index bucket to another index bucket.
 */
public class Driver {

	public static void main(String[] args) {
		Set<String> set = new HashSet<String>();
		
		set.add("BLR");
		set.add("CHENNAI");
		set.add("HYD");
		set.add("INDORE");
		set.add("PUNE");
		set.add("MUM");
		set.add("SANAWAD");
		set.add("AHM");
		set.add("DELHI");
		set.add("KHARGONE");
		set.add("KHANDWA");
		set.add("BEDIYA"); // 12th element

//		int hash1 = "HYD".hashCode();
//		int hash2 = "DELHI".hashCode();

//		System.out.println(hash1 == hash2);

		System.out.println(set);

		set.add("MYSORE"); // 13th element
		System.out.println(set);

	}

}
