package com.girish.collectors;

import java.util.DoubleSummaryStatistics;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.LongSummaryStatistics;
import java.util.stream.Collectors;

import com.streams.intermediate.Employee;
import com.streams.intermediate.EmployeeData;

public class UsingSummarizing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee> empList = new EmployeeData().getEmpList();
		DoubleSummaryStatistics sumOfSalary = empList.stream().collect(Collectors.summarizingDouble(Employee::getEmpSalary));
		IntSummaryStatistics sumOfEmpIds = empList.stream().collect(Collectors.summarizingInt(Employee::getEmpId));
		LongSummaryStatistics sumOfAges = empList.stream().collect(Collectors.summarizingLong(Employee::getEmpAge));
		System.out.println("sum="+sumOfSalary.getSum());
		System.out.println("count="+sumOfSalary.getCount());
		System.out.println("average="+sumOfSalary.getAverage());
		System.out.println("maximum="+sumOfSalary.getMax());
		System.out.println("minimum="+sumOfSalary.getMin());


		

	}

}
