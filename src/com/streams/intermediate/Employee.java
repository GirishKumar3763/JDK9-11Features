package com.streams.intermediate;

import java.util.List;

public class Employee {
	private int empId;
	private String empName;
	private int empAge;
	private String empDesignation;
	private double empSalary;
	private List<String> empSkills;

	public Employee(int empId, String empName, int empAge,
	                String empDesignation, double empSalary,List<String> empSkills) {
	    this.empId = empId;
	    this.empName = empName;
	    this.empAge = empAge;
	    this.empDesignation = empDesignation;
	    this.empSalary = empSalary;
	    this.empSkills=empSkills;
	}

	public int getEmpId() {
	    return empId;
	}

	public String getEmpName() {
	    return empName;
	}

	public int getEmpAge() {
	    return empAge;
	}

	public String getEmpDesignation() {
	    return empDesignation;
	}

	public double getEmpSalary() {
	    return empSalary;
	}
	

	public List<String> getEmpSkills() {
		return empSkills;
	}

	public void setEmpSkills(List<String> empSkills) {
		this.empSkills = empSkills;
	}

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", empAge=" + empAge + ", empDesignation="
				+ empDesignation + ", empSalary=" + empSalary + ", empSkills=" + empSkills + "]";
	}

}
