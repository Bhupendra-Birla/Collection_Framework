package com.kodewala.collection3.day49;

import java.util.ArrayList;
import java.util.List;

public class Driver {

	public static void main(String[] args) {
		ArrayList<Object> empId = new ArrayList<>();
		
		empId.add("101");
		empId.add("102");
		empId.add("103");
		empId.add("104");
		empId.add("105");
		empId.add("106");
		empId.add("107");

		
		ArrayList <Object >empName = new ArrayList <>();
		empName.add("Bhupendra");
		empName.add("Niraj");
		empName.add("Rohit");
		empName.add("Suraj");
		empName.add("Rudransh");
		empName.add("Vaidik");
		empName.add("Rohit");
		
		ArrayList <Object> empSalary = new ArrayList<>();
		empSalary.add("99000"); 
		empSalary.add("90500"); 
		empSalary.add("94000"); 
		empSalary.add("90000"); 
		empSalary.add("95000"); 
		empSalary.add("99000"); 
		empSalary.add("91000"); 
		
      List<Object>  empAllInfo =  new ArrayList<Object>();
 
      
      empAllInfo.addAll(empId);
      empAllInfo.addAll(empName);
      empAllInfo.addAll(empSalary);
		
		System.out.println(empAllInfo);

	}

}
