package com.streams.intermediate;

import java.util.List;
import java.util.stream.Collectors;

public class UsingMapToOperations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee> empList = new EmployeeData().getEmpList();
		List<String> getFilteredList = empList.stream().filter(i-> i.getEmpSalary()>=20000)
				                                       .map(Employee::getEmpDesignation)
				                                       .distinct()
				                                       .limit(4)
				                                       .skip(1)
				                                       .collect(Collectors.toList());
        getFilteredList.forEach(System.out::println);
        
        Double totalSalary = empList.stream().filter(i-> i.getEmpSalary()>=20000)
        		                             .mapToDouble(Employee::getEmpSalary)
        		                             .reduce(0.0,Double::sum);
        System.out.println("----totalSalary--"+totalSalary);
        
        Integer totalAge = empList.stream().filter(i-> i.getEmpSalary()>=20000)
                .mapToInt(Employee::getEmpAge)
                .reduce(0,Integer::sum);
         System.out.println("----totalAge--"+totalAge);
         
         Long totalEmpIds = empList.stream().filter(i-> i.getEmpSalary()>=20000)
                 .mapToLong(Employee::getEmpId)
                 .reduce(0,Long::sum);
          System.out.println("----totalEmpIds--"+totalEmpIds);
        
        
        
        

	}

}
