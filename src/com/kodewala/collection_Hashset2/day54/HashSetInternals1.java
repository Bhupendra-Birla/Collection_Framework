package com.kodewala.collection_Hashset2.day54;

import java.util.HashSet;
import java.util.Set;
/** For my understanding --------->
 * points of hashset ::
 * 1.unordered + it is used to store unique elements
 *
 * 2.In hashset multiple nulls are not allowed
 *  and null always will be in the first index.
 */
public class HashSetInternals1 {

	public static void main(String[] args) {
		
		Set<String > set  = new HashSet<String>();
		
		set.add("BLR");
		set.add("MUMBAI");
		set.add("HYD");
		set.add("CH");
		
		System.out.println(set);
		
		set.add(null);
		set.add(null);
		System.out.println(set);
		
		set.add("Aa");
		set.add("BB");
		
		String s1 = "Aa";
		String s2 = "BB";
		 int hash1 = s1.hashCode();
		 int hash2 = s2.hashCode();
		 
		int index1 = hash1 & 15;
		int index2 = hash2 & 15;
		
		System.out.println(index1);
		System.out.println(index2);
		System.out.println(set);
	}

}
