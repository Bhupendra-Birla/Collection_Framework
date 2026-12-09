package com.kodewala.collection1.day50;

import java.util.ArrayList;

public class Driver {

	public static void main(String[] args) {
		/**
		 * If an ArrayList default capacity is full then It will increase by 50% 
		 * of the current capacity .
		 * 
		 */
		ArrayList<String> list = new ArrayList<>();
		list.add("Bhupendra");
		list.add("Niraj");
		list.add("Ashwin");
		list.add("Rahul");
		list.add(null);
		list.add("Chetan");
		list.add("Chetan");
		list.add("Bhupendra");
		list.add("Niraj");
		list.add("Ashwin");
		list.add(null);
		
		
		System.out.println(list);
		

	}

}
