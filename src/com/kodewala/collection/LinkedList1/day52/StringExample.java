package com.kodewala.collection.LinkedList1.day52;

import java.util.HashSet;

class Person{

	@Override
	public int hashCode() {
		// TODO Auto-generated method stub
		return super.hashCode();
	}
	 
	 
 }
public class StringExample {

    public static void main(String[] args) {
    	
    HashSet<String> set = new HashSet<String>();
    set.add("blr");
    set.add("hyd");
    
    int hash = "blr".hashCode();
   
        
       int spreadHash = hash^(hash>>>16); //introduce in java 8
		int index = spreadHash & 15;
		System.out.println();
//       
 System.out.println(index);
//       
    }
}
