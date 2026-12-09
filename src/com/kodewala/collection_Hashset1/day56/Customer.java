package com.kodewala.collection_Hashset1.day56;
/**
 *  Q. What will happen if we override only Equals method in custom object ?
 * ---> If we override only equals then equals gives true but hashcode is different  it may store in different bucket index,s /across the bucket index.
 *  in case we are breaking contract of equals and hashcode method.
 *  Ex two objects have the same content then the equals() give true but it may store in different bucket index,s .
 *  ###GPT###
 *  Yes! Two logically equal objects may be stored in different buckets of a HashSet when you override only equals() but not hashCode().
 *  #############
 *  Q. what will happen when we override only hashCode() .
 *  --> at particular time  logically two same/equal element may store at  same bucket index / within the bucket index.
 *     
 *     
 *  Q. what is treeify/treefication.
 *  --> at particular index more than 8 element times hash collision occured than at 9th index  linkedlist ---> balanced tree  because 
 *  we are searching element in linkedList taking O(N) t/c . Balancetree taking O(LogN);
 *   Mandatory ---> minimum capacity is 64.
 *   
 *   
 */     
public class Customer {

	String firstName;
	String lastName;
	String email;
	
	public Customer(String firstName, String lastName, String email) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
	}
	@Override
	public boolean equals(Object c4) {
		Customer cus4 =(Customer)c4;
	return cus4.firstName.equals(this.firstName) && cus4.lastName.equals(this.lastName) && cus4.email.equals(this.email);
	}
	
//	@Override
//	public int hashCode() {
//		return this.firstName.hashCode()+  this.lastName.hashCode() + this.email.hashCode();
//	}
	
	
}
