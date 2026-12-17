package com.streams.intermediate;

import java.util.List;
import java.util.stream.Collectors;

public class UsingDistinctLimitSkip {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Employee> empList = new EmployeeData().getEmpList();
		List<String> getFilteredList = empList.stream().filter(i-> i.getEmpSalary()>=20000)
				                                       .map(Employee::getEmpDesignation)
				                                       .distinct()
				                                       .limit(4)
				                                       .skip(1)
				                                       .collect(Collectors.toList());
        getFilteredList.forEach(System.out::println);
	}

}
