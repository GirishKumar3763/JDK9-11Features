package com.girish.collectors;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import com.streams.intermediate.Employee;
import com.streams.intermediate.EmployeeData;

public class UsingCollectingAndThen {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee> empList = new EmployeeData().getEmpList();

		Map<String, Long> result = empList.stream()
		        .collect(Collectors.groupingBy(
		                Employee::getEmpDesignation,
		                Collectors.collectingAndThen(
		                        Collectors.counting(),
		                        Function.identity()
		                )
		        ));

		System.out.println(result);

	}

}
