package com.kodewala.collection.ArrayList1.day49;

public class Driver {
//Collection --> are group of similar type of things.
	public static void main(String[] args) {
		
		//storing the data 
		int price [] = {1000,20000,300, 4000, 500};
		
//		process the data
		
		for(int i=0; i<price.length; i++) {
			int currentPrice =  price[i];
			
			if(currentPrice>1000) {
				System.out.print(currentPrice + " ");
			}
		}

	}

}
