package com.kodewala.collection.ArrayList1.day49;

import java.util.ArrayList;

/**Collection --> group of same and different types of elements /objects.
 * Framework --> gives common feature / Common Functionality or ready made code. 
 *  Points of ArrayList 
 * 1.It is introduce in java 1.2v. it is an implementation of collection framework. 
 * 2. It allows us to store Ordered elements or objects.
 * 3. Duplicates elements are allowed.
 * 4. Multiple nulls are allowed.
 * 5. Default capacity is 10
 * 6. incremental capacity is 50 % of current capacity.
 */
public class ArrayListExp1 {

	public static void main(String[] args) {
		
		ArrayList <String>learners  = new ArrayList<String>(16);
		
    learners.add("Bhupendra");
    learners.add("Niraj");
    learners.add("Rudransh");
    learners.add("Vaidik");
    learners.add("Bhupendra");
    learners.add("Arghya");
    learners.add("Niraj");
    learners.add(null);
    learners.add(null);
    
    
    System.out.println(learners);
    
	}

}
