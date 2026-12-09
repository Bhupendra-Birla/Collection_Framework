package com.kodewala.collection_TreeSet2.day58;

public class EmployeeSortingBySalary implements Comparable<EmployeeSortingBySalary>{
	Integer eId;
	String eName;
	Double eSalary;
	
	public EmployeeSortingBySalary(Integer eId, String eName, Double eSalary) {
		super();
		this.eId = eId;
		this.eName = eName;
		this.eSalary = eSalary;
	}

	@Override
	public int compareTo(EmployeeSortingBySalary ess) {
		System.out.println("Compare New Employee Salary :: "+this.eSalary + " Existing Employee ::" +ess.eSalary +"  = " + this.eSalary.compareTo(ess.eSalary));
		return this.eSalary.compareTo(ess.eSalary);  // this give treeset ascending order
//		return ess.eSalary.compareTo(this.eSalary); //this gives treeset descending order
	}
	
	@Override
	public String toString() {
		
		return " Emp Name :: " + this.eName + " Emp Salary :: " + this.eSalary;
	}
	
	
}
