package com.girish.collectors;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import com.streams.intermediate.Employee;
import com.streams.intermediate.EmployeeData;

public class UsingPartitioningBy {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee> empList = new EmployeeData().getEmpList();

		Map<Boolean, Optional<Employee>> result = empList.stream()
		        .collect(Collectors.partitioningBy(
		                e -> e.getEmpAge() > 20,
		                Collectors.maxBy(
		                        Comparator.comparingDouble(Employee::getEmpSalary)
		                )
		        ));

		System.out.println(result);
	}

}
