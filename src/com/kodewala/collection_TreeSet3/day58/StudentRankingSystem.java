package com.kodewala.collection_TreeSet3.day58;

public class StudentRankingSystem implements Comparable<StudentRankingSystem> {

	Integer sRNo;
	String sName;
	Integer sMarks;

	public StudentRankingSystem(Integer sRNo, String sName, Integer sMarks) {
		super();
		this.sRNo = sRNo;
		this.sName = sName;
		this.sMarks = sMarks;
	}

	@Override
	public int compareTo(StudentRankingSystem s) {
		
	int result =  s.sMarks.compareTo(this.sMarks);
	
	if(result == 0) {
		return  s.sRNo.compareTo(this.sRNo);
	}
	return  s.sMarks.compareTo(this.sMarks);

}
	
	@Override
	public String toString() {
		
		return "Student RollNo : " + this.sRNo + " Student Name : " + this.sName+ " Student Marks :" + this.sMarks;
	}
}
