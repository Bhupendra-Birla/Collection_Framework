package com.kodewala.collection_Hashset2.day55;

public class Driver {

	public static void main(String[] args) {
		
		//If two objects are meaningfully same/equal then the hashcode must be same.
		
		String s1 = "kodewala";
		String s2 = "kodewala";
		
		System.out.println(s1.equals(s2));
		
		System.out.println(s1.hashCode() + " " +s2.hashCode());

	}

}
