package com.kodewala.collection_TreeSet3.day58;

import java.util.Set;
import java.util.TreeSet;

public class Driver {

	public static void main(String[] args) {
		
		Set<StudentRankingSystem> set = new TreeSet<StudentRankingSystem>();
		
		StudentRankingSystem s1 = new StudentRankingSystem(101, "Bhupendra", 80);
		StudentRankingSystem s2 = new StudentRankingSystem(102, "Akshat", 81);
		StudentRankingSystem s3 = new StudentRankingSystem(103, "Niraj", 82);
		StudentRankingSystem s4 = new StudentRankingSystem(101, "Bhupendra", 80);
		StudentRankingSystem s5 = new StudentRankingSystem(101, "Ashwin", 80);
		

		set.add(s1);
		set.add(s2);
		set.add(s3);
		set.add(s4);
		set.add(s5);
		
	System.out.println(set);
		
		
	}

}
