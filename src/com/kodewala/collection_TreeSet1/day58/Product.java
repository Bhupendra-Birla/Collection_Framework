package com.kodewala.collection_TreeSet1.day58;

public class Product implements Comparable<Product> {

	String productName;
	String productType;
	Double productPrice;
	
	public Product(String productName, String productType , Double productPrice) {
		super();
		this.productName = productName;
		this.productType = productType;
		this.productPrice = productPrice;
	}

	@Override
	public int compareTo(Product p) {
		System.out.println("Comparing New element ::  " + this.productPrice + " existing element :: " + p.productPrice);
		System.out.println("result is :: " + this.productPrice.compareTo(p.productPrice));
		
//		int result = this.productName.compareTo(p.productName);
//		if(result ==0) {
//			this.productType.compareTo(p.productType);
//		}
		return this.productPrice.compareTo(p.productPrice);
	}
	
	@Override
	public String toString() {
		
		return "Product name :: " + this.productName + " Product Type :: " + this.productType;
	}
	
	
	
	
}
