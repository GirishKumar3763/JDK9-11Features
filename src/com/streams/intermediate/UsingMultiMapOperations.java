package com.streams.intermediate;

import java.util.List;
import java.util.stream.Collectors;

public class UsingMultiMapOperations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee> empList = new EmployeeData().getEmpList();		
		//using map
		System.out.println("using map");
		List<List<String>> resultUsingMap = empList.stream()
		        .map(Employee::getEmpSkills)
		        .collect(Collectors.toList());
		resultUsingMap.forEach(System.out::print);
		System.out.println("using flatmap");
		List<String> resultUsingFlatMap = empList.stream().flatMap(fp->fp.getEmpSkills().stream()).distinct().collect(Collectors.toList());
		resultUsingFlatMap.forEach(System.out::println);
		System.out.println("using mapMulti");
		List<String> resultUsingMapMulti = empList.stream()
		        .<String>mapMulti((employee, consumer) ->
		                employee.getEmpSkills().forEach(consumer))
		        .collect(Collectors.toList());
		resultUsingMapMulti.forEach(System.out::println);
		

	}

}
