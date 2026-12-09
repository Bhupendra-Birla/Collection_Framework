package com.kodewala.collection_Hashset1.day56;

import java.util.HashSet;
import java.util.Set;

public class Driver {

	public static void main(String[] args) {
		
		Set<Customer> set = new HashSet<Customer>();
		
		Customer c1 = new Customer("Bhupendra","Birla" ,"bbirla9033@gmail.com");
		Customer c2 = new Customer("Lalit","Birla" ,"Lbirla5833@gmail.com");
		Customer c3 = new Customer("Niraj","patel" ,"npatel923@gmail.com");
		Customer c4 = new Customer("Bhupendra","Birla" ,"bbirla9033@gmail.com");
		
		set.add(c1);
		set.add(c2);
		set.add(c3);
		set.add(c4);
		System.out.println(set.size());

		System.out.println(c1.equals(c4) + " "+ c1.hashCode() +  " "+c4.hashCode());
		
//		System.out.println(c1.hashCode()+" "+ c4.hashCode());
		
	}

}
