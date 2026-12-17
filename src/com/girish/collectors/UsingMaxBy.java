package com.girish.collectors;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.streams.intermediate.Employee;
import com.streams.intermediate.EmployeeData;

public class UsingMaxBy {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee> empList = new EmployeeData().getEmpList();
		Optional<Employee> salary = empList.stream().collect(Collectors.maxBy(Comparator.comparingDouble(Employee::getEmpSalary)));
		System.out.println(salary.get().getEmpSalary());


	}

}
