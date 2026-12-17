package com.girish.terinary;

import java.util.List;

import com.streams.intermediate.Employee;
import com.streams.intermediate.EmployeeData;

public class UsingForEachOperations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Employee> empList = new EmployeeData().getEmpList();
		Double totalSalary = empList.stream().filter(i-> i.getEmpSalary()>=20000)
                .mapToDouble(Employee::getEmpSalary)
                .reduce(0.0,Double::sum);
        System.out.println("----totalSalary--"+totalSalary);
		

	}

}
