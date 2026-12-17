package com.girish.collectors;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.streams.intermediate.Employee;
import com.streams.intermediate.EmployeeData;

public class UsingFlatMapping {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee> empList = new EmployeeData().getEmpList();
		Map<String, List<Object>> empMap = empList.stream().collect(Collectors.groupingBy(Employee::getEmpDesignation,
				                                       Collectors.flatMapping(e->e.getEmpSkills().stream().distinct(), 
				                                       Collectors.toList() )));
		empMap.forEach((k,v)->System.out.println("k="+k+"-v="+v));

	}

}
