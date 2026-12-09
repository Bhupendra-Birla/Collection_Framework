package com.kodewala.collection_Hashset2.day55;

public class Employee {

	// data hiding

	private int eId;
	private String eName;
	private String eDep;

	public Employee(int eId, String eName, String eDep) {
		this.eId = eId;
		this.eName = eName;
		this.eDep = eDep;
}

	public void setEId(int eId) {
		this.eId = eId;
	}

	public int getEId() {
		return eId;
	}

	public String geteName() {
		return eName;
	}

	public void seteName(String eName) {
		this.eName = eName;
	}

	public String geteDep() {
		return eDep;
	}

	public void seteDep(String eDep) {
		this.eDep = eDep;
	}

	@Override
	public boolean equals(Object e3) {
		Employee emp3 = (Employee) e3;
        boolean result = emp3.eDep.equals(this.eDep);
		return result;
     }
	
	public int hashCode() {
		int hash = this.eDep.hashCode();
		return hash; 
	}

}
