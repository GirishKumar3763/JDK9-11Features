package com.girish.collectors;

import java.util.List;
import java.util.stream.Collectors;

import com.streams.intermediate.Employee;
import com.streams.intermediate.EmployeeData;

public class UsingToList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       
		List<Employee> empList = new EmployeeData().getEmpList();
		List<Integer> getFilteredList = empList.stream().filter(i-> i.getEmpSalary()<=70000 && i.getEmpDesignation().equals("Software Tester")).map(Employee::getEmpId).collect(Collectors.toList());
        getFilteredList.forEach(System.out::println); 
		
	}

}
