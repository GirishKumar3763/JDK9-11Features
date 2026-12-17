package com.girish.collectors;

import java.util.List;
import java.util.stream.Collectors;

import com.streams.intermediate.Employee;
import com.streams.intermediate.EmployeeData;

public class UsingJoining {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee> empList = new EmployeeData().getEmpList();
		String namesList = empList.stream().map(Employee::getEmpName).collect(Collectors.joining(","));
		System.out.println("namesList="+namesList);

	}

}
