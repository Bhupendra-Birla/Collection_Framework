package com.kodewala.collection_Hashset1.day53;

import java.util.HashSet;

public class Driver1 {

	public static void main(String[] args) {
		
		String element = "Chennai";
		
		int hash =  element.hashCode();
		System.out.println(hash);
		
		//bitwise AND operator hash & (N-1) ----> 65864  & 15 --> 0 to 15  --> index
		//this is formula of calculating hash index in which index element will get stored.
		int spreadHash = hash^(hash>>>16); //introduce in java 8 //reduce hash collision
		int index = spreadHash & 15;   //till java 7
		
		System.out.println(index);
		
		//default capacity of Hashset is 16;  after exceeding the  current capacity  then 
		//then the new capacity is double of  current capacity.
		
		HashSet<String > set = new HashSet<String>();
		
		set.add("hyd");
		set.add("bangalore");
		set.add("ch");
		set.add("indore");
		set.add("pune");
		set.add("mumbai");
		set.add("sanawad");
		set.add("bediya");
		set.add("khandwa");
		set.add("nagpur");
		set.add("ahm");
		set.add("mysore");
		set.add("khargone");
		
		
		System.out.println(set);

	}

}
