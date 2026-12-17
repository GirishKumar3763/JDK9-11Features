package com.girish.terinary;

import java.util.List;
import java.util.stream.Collectors;

import com.streams.intermediate.Employee;
import com.streams.intermediate.EmployeeData;

public class UsingDropWhileVsTakeWhile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee> empList = new EmployeeData().getEmpList();
		List<Double> salary = empList.stream().distinct()
                .mapToDouble(Employee::getEmpSalary).boxed().collect(Collectors.toList());
                
        System.out.println("----Using salary--"+salary);
		List<Double> takeWhileSalary = empList.stream().takeWhile(i-> i.getEmpSalary()>=100000)
                .mapToDouble(Employee::getEmpSalary).boxed().collect(Collectors.toList());
                
        System.out.println("----Using takewhile--"+takeWhileSalary);
        
    	List<Double> dropWhileSalary = empList.stream().dropWhile(i-> i.getEmpSalary()>=100000)
                .mapToDouble(Employee::getEmpSalary).boxed().collect(Collectors.toList());
                
        System.out.println("----Using dropwhile--"+dropWhileSalary);

	}

}
