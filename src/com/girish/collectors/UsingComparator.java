package com.girish.collectors;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import com.streams.intermediate.Employee;
import com.streams.intermediate.EmployeeData;

public class UsingComparator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee> empList = new EmployeeData().getEmpList();
		List<Employee> result = empList.stream()
		        .sorted(Comparator.comparingDouble(Employee::getEmpSalary))
		        .collect(Collectors.toList());
		System.out.println(result);
		List<Employee> resultMulti = empList.stream().sorted(Comparator.comparing(Employee::getEmpSalary).thenComparingInt(Employee::getEmpAge).reversed()).collect(Collectors.toList());
		System.out.println(resultMulti);
	}

}
