package com.kodewala.collection2.day50;

import java.util.ArrayList;
/**
 * ArrayList is used to read/ access the elements randomly.  --> T/C  O(1)
 */
public class Driver {
public static void main(String[] args) {
	
	ArrayList <Integer> list = new ArrayList <Integer>();
	list.add(10);
	list.add(20);
	list.add(30);
	list.add(30);
	list.add(40);
	list.add(50);
	list.add(60);
	list.add(70);
	System.out.println(list);
	//remove the element from the list and moving towards right
	// So T/C will become  O(n)
	list.remove(3);
	System.out.println(list);
}
}
