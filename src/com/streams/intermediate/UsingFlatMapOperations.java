package com.streams.intermediate;

import java.util.List;
import java.util.stream.Collectors;

public class UsingFlatMapOperations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Employee> empList = new EmployeeData().getEmpList();
		List<String> skillsList = empList.stream().filter(i-> i.getEmpSalary()<=70000).flatMap(fp->fp.getEmpSkills().stream()).distinct().collect(Collectors.toList());
		skillsList.forEach(System.out::println);     
		
        

	}

}
