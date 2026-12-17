package com.girish.collectors;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.streams.intermediate.Employee;
import com.streams.intermediate.EmployeeData;

public class UsingFiltering {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee> empList = new EmployeeData().getEmpList();
		Map<String, List<String>>empMap =  empList.stream().collect(Collectors.groupingBy(Employee::getEmpDesignation,
                                                  Collectors.filtering(i->i.getEmpSalary()>20000, Collectors.mapping(Employee::getEmpName, Collectors.toList()))));
        System.out.println(empMap);
		

	}

}
