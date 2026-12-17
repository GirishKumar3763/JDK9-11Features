package com.girish.terinary;

import java.util.List;
import java.util.stream.Collectors;

import com.streams.intermediate.Employee;
import com.streams.intermediate.EmployeeData;

public class UsingCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Employee> empList = new EmployeeData().getEmpList();
		long count = empList.stream().filter(i-> i.getEmpSalary()<=70000).flatMap(fp->fp.getEmpSkills().stream()).distinct().count();
		System.out.println("count="+count);

	}

}
