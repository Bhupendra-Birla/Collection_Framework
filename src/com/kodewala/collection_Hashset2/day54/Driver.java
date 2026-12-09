package com.kodewala.collection_Hashset2.day54;

import java.util.HashSet;
import java.util.Set;
/**
 * 1. hashcode is calculate for an element
 *  
 * 
 */
public class Driver {

	public static void main(String[] args) {
		
		Set<String> set = new HashSet<String>();
		/**
		 * 1.internally hashmap is calculating hashcode for element "BLR".
		 * "BLR".hashcode()----> 65432
		 * 2. identify the bucket index where element "BLR" can be stored.
		 * 3. using bitwise AND operator we find the bucket index  ---> 3. 
		 * 4. we are not add element directly inside index
		 * 5. it will be created  linkedlist with one node. then element will be stored there.
		 * 6. for element "Chennai" repeat  steps 1 to 5
		 * 7. and index will be 2nd index
		 * 8. in some case
		 * 9. jvm returns same hashcode for different elements.
		 * 10. for add the "delhi" ---> "delhi".hashcode() ---->65432
		 * 11. index will be   --->3
		 * 12. it will check if any element already present in bucket or not.
		 * 13. not present then directly added
		 * 14. if it is present then two situtation comes
		 * 15. either duplicate or different element
		 * 16. in this case equals method comes into picture 
		 * 17. check with existElement.equals(newElement)--> true --> it is duplicate -->hashset will not allowed
		 * 18.else if , existElement.equals(newElement)---> false --> it is not duplicate--->
		 * 19. added to existing linked list.
		 * 
		 */
		set.add("BLR");  
		                 
		set.add("Chennai");
		set.add("Delhi");
		
		set.add("Aa");
        set.add("BB");
        String s1 = "Aa";
        String s2 = "BB";
        int hash1 = s1.hashCode();
        int hash2 = s2.hashCode();
        
        int index1 = hash1 & 15;  // both are store at same index
        int index2 = hash2 & 15;
        System.out.println(index1);
        System.out.println(index2);
        System.out.println(hash1);
        System.out.println(hash2);
        System.out.println(set.contains("Aa"));
//        System.out.println("Aa".hashCode());
//        
//		System.out.println("BB".hashCode());
		

	}

}
