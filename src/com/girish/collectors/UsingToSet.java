package com.girish.collectors;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import com.streams.intermediate.Employee;
import com.streams.intermediate.EmployeeData;

public class UsingToSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee> empList = new EmployeeData().getEmpList();
		Set<String> setOfSkills = empList.stream().flatMap(fm->fm.getEmpSkills().stream()).collect(Collectors.toSet());
		setOfSkills.forEach(System.out::println);

	}

}
