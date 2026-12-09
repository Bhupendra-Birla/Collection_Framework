package com.kodewala.collection_Hashset2.day54;

public class Employee {

	int empId;
	String empName;
	double empSalary;
	
	public Employee(int empId, String empName ,double empSalary) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empSalary = empSalary;
	}
	
	
	 @Override
	public String toString() {
		
		return "EmpId" + empId + "EmpName" + empName + "EmpSalary" + empSalary ;
	}

}
