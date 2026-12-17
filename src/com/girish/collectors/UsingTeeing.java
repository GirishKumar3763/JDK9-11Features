package com.girish.collectors;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import com.streams.intermediate.Employee;
import com.streams.intermediate.EmployeeData;

public class UsingTeeing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Employee> empList = new EmployeeData().getEmpList();
		
		String result = empList.stream()
		        .collect(Collectors.teeing(
		                Collectors.maxBy(
		                        Comparator.comparingDouble(Employee::getEmpSalary)
		                ),
		                Collectors.minBy(
		                        Comparator.comparingDouble(Employee::getEmpSalary)
		                ),
		                (max, min) ->
		                        "Maximum Salary = " + max.get().getEmpSalary()
		                        + ", Minimum Salary = " + min.get().getEmpSalary()
		        ));

		System.out.println(result);

	}

}
