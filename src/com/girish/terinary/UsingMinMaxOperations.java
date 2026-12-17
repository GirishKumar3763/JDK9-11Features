package com.girish.terinary;

import java.util.List;
import java.util.Optional;

import com.streams.intermediate.Employee;
import com.streams.intermediate.EmployeeData;

public class UsingMinMaxOperations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Employee> empList = new EmployeeData().getEmpList();
		Optional<String> empMin =empList.stream().min((a,b)->a.getEmpName().length() - b.getEmpName().length()).map(Employee::getEmpName);
		empMin.ifPresent(System.out::println);
        System.out.println("before --");
        Optional<String> empMax =empList.stream().max((a,b)->a.getEmpName().length() - b.getEmpName().length()).map(Employee::getEmpName);
        empMax.ifPresent(System.out::println);
        
		
	}

}
