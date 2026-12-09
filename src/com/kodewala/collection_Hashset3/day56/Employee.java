package com.kodewala.collection_Hashset3.day56;

public class Employee {

	Integer eId;
	String eName;
	String eDept;

	public Employee(int eId, String eName, String eDept) {
		super();
		this.eId = eId;
		this.eName = eName;
		this.eDept = eDept;
	}

	@Override
	public boolean equals(Object e3) {
		Employee emp3 = (Employee) e3;
		return emp3.eId.equals(e3) & emp3.eName.equals(e3) & emp3.eDept.equals(e3);

	}

	@Override
	public int hashCode() {
		return 124302203;
	}
	

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "Emp ID " + eId+ "," + "Emp Name " + eName + "," +"Emp Dept " +eDept;
	}

}
