package com.girish.terinary;

import java.util.List;

import com.streams.intermediate.Employee;
import com.streams.intermediate.EmployeeData;

public class UsingMatchOperations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee> empList = new EmployeeData().getEmpList();
		boolean anyMatch = empList.stream().flatMap(s->s.getEmpSkills().stream())
				                           .anyMatch(s->s.startsWith("S"));
		boolean allMatch = empList.stream().flatMap(s->s.getEmpSkills().stream())
                .allMatch(s->s.startsWith("S"));
		boolean noneMatch = empList.stream().flatMap(s->s.getEmpSkills().stream())
                .noneMatch(s->s.startsWith("S"));
		System.out.println("anyMatch="+anyMatch+"--allMatch="+allMatch+"--noneMatch="+noneMatch);
		

	}

}
