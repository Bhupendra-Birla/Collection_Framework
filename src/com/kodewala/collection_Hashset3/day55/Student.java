package com.kodewala.collection_Hashset3.day55;

public class Student {
	// Integer is a wrapper class it used to deal with object
	// int , float,double...... is primitive type
	private Integer sRId;
	private String sName;
	private String sCourse;

	public Student(int sRId, String sName, String sCourse) {
		super();
		this.sRId = sRId;
		this.sName = sName;
		this.sCourse = sCourse;
	}

	@Override
	public boolean equals(Object s4) {
		Student stu4 = (Student) s4;
		boolean result = stu4.sRId.equals(this.sRId);
		return result;
	}

	public int hashCode() {
		int hash = this.sName.hashCode();
		return hash;
	}
//toString method is used to covert object information into String 
	public String toString() {
		return "Student Roll" + " " + sRId + " " + "Student Name" + " " + sName + " " + "Student Course" + " " + sCourse
				+ " ";
	}

}
