package com.girish.collectors;

import java.util.List;
import java.util.stream.Collectors;

import com.streams.intermediate.Employee;
import com.streams.intermediate.EmployeeData;

public class UsingSumming {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee> empList = new EmployeeData().getEmpList();
		Double sumOfSalary = empList.stream().collect(Collectors.summingDouble(Employee::getEmpSalary)); 
		Integer sumOfEmpId = empList.stream().collect(Collectors.summingInt(Employee::getEmpId));
		Long sumOfAges = empList.stream().collect(Collectors.summingLong(Employee::getEmpAge));
        System.out.println("sumOfSalary="+sumOfSalary+"--sumOfEmpId="+sumOfEmpId+"--sumOfAges="+sumOfAges);
	}

}
