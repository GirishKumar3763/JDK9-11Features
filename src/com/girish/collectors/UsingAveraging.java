package com.girish.collectors;

import java.util.List;
import java.util.stream.Collectors;

import com.streams.intermediate.Employee;
import com.streams.intermediate.EmployeeData;

public class UsingAveraging {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee> empList = new EmployeeData().getEmpList();
		Double avgSalary = empList.stream().collect(Collectors.averagingDouble(Employee::getEmpSalary));
		Double avgEmpId = empList.stream().collect(Collectors.averagingInt(Employee::getEmpId));
		Double avgAge = empList.stream().collect(Collectors.averagingLong(Employee::getEmpAge));
		System.out.println("salary="+avgSalary+"+empId="+avgEmpId+"+age="+avgAge);


		

	}

}
