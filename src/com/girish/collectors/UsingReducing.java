package com.girish.collectors;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import com.streams.intermediate.Employee;
import com.streams.intermediate.EmployeeData;

public class UsingReducing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee> empList = new EmployeeData().getEmpList();
		Optional<Employee> result= empList.stream().collect(Collectors.reducing((e1, e2) -> e1.getEmpAge() > e2.getEmpAge() ? e1 : e2));
		System.out.println(result);
		
		List<Integer> numbers = List.of(10, 20, 30, 40, 50);
		Integer resultIn = numbers.stream()
		        .collect(Collectors.reducing(
		                Integer.MIN_VALUE,
		                Integer::max
		        ));

		System.out.println(resultIn);
		
		

	}

}
