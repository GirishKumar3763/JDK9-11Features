package com.streams.intermediate;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class UsingPeekOperation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Employee> empList = new EmployeeData().getEmpList();	
		List<Integer> getFilteredList = empList.stream().map(Employee::getEmpId)
				                                        .sorted(Comparator.reverseOrder())
				                                        .peek(emp->System.out.println(emp))
				                                        .collect(Collectors.toList());
      //  getFilteredList.forEach(System.out::println);
		  


	}

}
