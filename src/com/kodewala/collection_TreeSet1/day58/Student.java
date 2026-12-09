package com.kodewala.collection_TreeSet1.day58;

public class Student implements Comparable<Student> {

	String sId;
	String sName;
	
	public Student(String sId, String sName) {
		super();
		this.sId = sId;
		this.sName = sName;
	}
   @Override
	public int compareTo(Student stu) {
	
	System.out.println("comparing new Student  " + this.sId +" against(Exsiting Student ) " + stu.sId);
	System.out.println("result is : " + this.sId.compareTo(stu.sId));
		return this.sId.compareTo(stu.sId) ;
	}
	
  
   @Override
public String toString() {
	// TODO Auto-generated method stub
	return "Student ID :: " + this.sId + " Student Name :: " + this.sName; 
}
}
