package com.girish.optional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.streams.intermediate.Employee;
import com.streams.intermediate.EmployeeData;

public class OptionalOperations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//using empty()
		Optional<Employee> employee = Optional.empty();
		System.out.println(employee);
		
		List<Employee> empList = new EmployeeData().getEmpList();
		//using of
		Optional<List<String>> empNames = Optional.of(empList.stream().map(Employee::getEmpName).collect(Collectors.toList()));
		System.out.println("using of-->"+empNames.get());
		//using ofNullable
		Optional<List<String>> empNamesUsingofNullable = Optional.ofNullable(empList.stream().map(Employee::getEmpName).collect(Collectors.toList()));
		if (empNamesUsingofNullable.isPresent()) {
			System.out.println("using ofNullable-->"+empNamesUsingofNullable.get());
		}
		
		
		

	}

}
