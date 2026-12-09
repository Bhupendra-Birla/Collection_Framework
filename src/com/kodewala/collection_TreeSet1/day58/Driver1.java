package com.kodewala.collection_TreeSet1.day58;

import java.util.Set;
import java.util.TreeSet;

public class Driver1 {

	public static void main(String[] args) {
		
		Set<Product> set = new TreeSet<Product>();
		
		Product p1 = new Product("Iphone18", "electronic" ,180000.0);
		Product p2 = new Product("LG500", "electronic",55000.0);
		Product p3 = new Product("SamsungS20", "electronic",110000.0);
		Product p4 = new Product("Iphone18", "electronic",180000.0);
		Product p5 = new Product("Zylo", "electronic",45000.0);
		Product p6 = new Product("suzuki", "electronic" ,950000.0);
		Product p7 = new Product("hyundai", "electronic" , 870000.0);
		
		set.add(p1);
		set.add(p2);
		set.add(p3);
     	set.add(p4);
     	set.add(p5);
     	set.add(p6);
     	set.add(p7);
		
		System.out.println(set);

	}

}
