package com.kodewala.collection_Hashset3.day54;

public class Employee {

	private int empId;
	private String empName;
	private String empDep;

	public Employee(int empId, String empName, String empDep) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empDep = empDep;
	}

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public String getEmpDep() {
		return empDep;
	}

	public void setEmpDep(String empDep) {
		this.empDep = empDep;
	}

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", empDep=" + empDep + "]";
	}

	@Override
	public int hashCode() {
		return Integer.hashCode(empId);
	}

	@Override
	public boolean equals(Object obj) {

		if (this == obj) {
			return true;
		}

		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}

		Employee employee = (Employee) obj;

		return this.empId == employee.empId;
	}

}
