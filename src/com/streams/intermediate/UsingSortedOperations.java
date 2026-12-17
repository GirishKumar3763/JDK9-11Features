package com.streams.intermediate;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class UsingSortedOperations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee> empList = new EmployeeData().getEmpList();
		//ascending
		List<Integer> getFilteredList = empList.stream().map(Employee::getEmpId).sorted().collect(Collectors.toList());
        getFilteredList.forEach(System.out::println);
		System.out.println("----Before---");
        //descending
        List<Integer> getDescendingList = empList.stream().map(Employee::getEmpId).sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        getDescendingList.forEach(System.out::println);

	}

}
