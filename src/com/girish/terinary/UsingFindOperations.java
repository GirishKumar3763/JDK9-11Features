package com.girish.terinary;

import java.util.List;
import java.util.Optional;

import com.streams.intermediate.Employee;
import com.streams.intermediate.EmployeeData;

public class UsingFindOperations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee> empList = new EmployeeData().getEmpList();
		Optional<String> findAnyStr = empList.stream().filter(i->i.getEmpDesignation().startsWith("S")).findAny().map(Employee::getEmpName);
		findAnyStr.ifPresent(i-> System.out.println(i));
		System.out.println("--findfirst--");
		Optional<String> findFirstStr = empList.stream().findFirst().map(Employee::getEmpName);
		findFirstStr.ifPresent(i-> System.out.println(i));
		
	}

}
