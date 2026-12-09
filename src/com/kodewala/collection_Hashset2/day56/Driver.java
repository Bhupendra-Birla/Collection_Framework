package com.kodewala.collection_Hashset2.day56;

import java.util.HashSet;

public class Driver {

	public static void main(String[] args) {
		
		HashSet<Product> set = new HashSet<Product>();
		
		Product p1 = new Product(101,"Almond", 2 , 660);
		Product p2 = new Product(102,"Keshav", 1 , 300);
		Product p3 = new Product(103,"Honey", 2 , 140);
		Product p4 = new Product(101,"Almond", 2 , 660);
		
		set.add(p1);
		set.add(p2);
		set.add(p3);
		set.add(p4);
		
//		p4.setpId(105);
		
		System.out.println(set.size());
		
		System.out.println(p1.equals(p4) +  " "+ p1.hashCode() +" "+ p4.hashCode());

	}

}
