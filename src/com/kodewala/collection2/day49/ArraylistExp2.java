package com.kodewala.collection2.day49;

import java.util.ArrayList;

public class ArraylistExp2 {

	public static void main(String[] args) {
		
		ArrayList <String>listOfGrocery = new ArrayList<String>();
		listOfGrocery.add("Dry fruits");
		listOfGrocery.add(" fruits");
		listOfGrocery.add("Sev");
		listOfGrocery.add(null);
		listOfGrocery.add(" Oil");
		listOfGrocery.add("Winter things");
		listOfGrocery.add("fruits");
		listOfGrocery.add(null);
		
		System.out.println(listOfGrocery);
		
		listOfGrocery.remove("fruits");
	
		System.out.println(listOfGrocery);
		
		listOfGrocery.addAll(listOfGrocery);
		
		System.out.println(listOfGrocery);
		

	}

}
