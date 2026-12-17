package com.girish.collectors;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import com.streams.intermediate.Employee;
import com.streams.intermediate.EmployeeData;

public class UsingToMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee> empList = new EmployeeData().getEmpList();
		Map<Integer,String> empMap = empList.stream().collect( Collectors.toMap(Employee::getEmpId,Employee::getEmpName));
		System.out.println(empMap);
		Map<Integer,Employee> empObj = empList.stream().collect(Collectors.toMap(Employee::getEmpId, Function.identity()));
		System.out.println(empObj);

	}

	
}
