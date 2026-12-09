package com.kodewala.collection_Hashset1.day54;

import java.util.HashSet;
import java.util.Set;

/**
 * 1.calulate the hashcode for element "BLR".
 *   "BLR".hashcode()-->245638
 * 2. identify the bucket index
 * 3. hash & (capacity-1)
 *   245638 & 6 --> 3rd index
 * 4. assume it identify 3rd index
 *    and directly element is not stored .
 * 5. internally linkedlist is created for particular index and 
 *   store the  element /object in linked list
 * 6. set.add("chennai");
 *  internally calculating  hashcode for the "delhi" element/object.
 * 7. doing same thing bw 1 to 5
 * 8. when set.add("delhi");  
 * 9. internally calculating hashcode() --> 245638
 * if hashcode of delhi and BLR is same . it is called  hash Collision
 *  HashMap checks the hash values of the existing and new keys. When their hashes/elements match, it uses the equals() method to compare the keys.
-
 * 10.If equals() returns true, the keys are considered equal, so HashSet does not add a duplicate element.
   If equals() returns false, HashMap creates a new node and stores it in the same bucket.
 * 
 *   if it is false then one new node created and added with existing linkedlist.  <--- when hashCollision occur 
 *  
 */  
public class Driver {

	public static void main(String[] args) {
		                     // hashset internally use hashmap to store elements
		Set<String> set = new HashSet<String>();
		
		set.add("BLR"); //internally calculate hashcode() for BLR
		//identify the bucket index
		set.add("HYD");
		set.add("MUM");
		set.add("CH");
		set.add("PUNE");
		set.add("MYSORE");
		set.add("DELHI");
		set.add(null);
		set.add(null);
		
System.out.println(set);
	}

}
