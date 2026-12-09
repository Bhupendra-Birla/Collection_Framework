package com.kodewala.collection_Hashset2.day56;

public class Product {

	private Integer pId;
	private String pName;
	private Integer pQuantity;
	private Double pPrice;
	
	public Product(int pId, String pName, int pQuantity, double pPrice) {
		super();
		this.pId = pId;
		this.pName = pName;
		this.pQuantity = pQuantity;
		this.pPrice = pPrice;
	}
	
public boolean equals(Object p4) {
	 Product prod4=(Product)p4;
	return prod4.pId.equals(this.pId) & prod4.pName.equals(this.pName) & prod4.pQuantity.equals(this.pQuantity)
			& prod4.pPrice.equals(this.pPrice);
	
}
	
//	public int hashCode() {
//		return this.pId.hashCode() + this.pName.hashCode()+ this.pPrice.hashCode()+ this.pQuantity.hashCode();
//	}

	public Integer getpId() {
		return pId;
	}

	public void setpId(Integer pId) {
		this.pId = pId;
	}

	public String getpName() {
		return pName;
	}

	public void setpName(String pName) {
		this.pName = pName;
	}

	public Integer getpQuantity() {
		return pQuantity;
	}

	public void setpQuantity(Integer pQuantity) {
		this.pQuantity = pQuantity;
	}

	public Double getpPrice() {
		return pPrice;
	}

	public void setpPrice(Double pPrice) {
		this.pPrice = pPrice;
	}

	
	
	
}
