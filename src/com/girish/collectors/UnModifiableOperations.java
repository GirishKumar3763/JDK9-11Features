package com.girish.collectors;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import com.streams.intermediate.Employee;
import com.streams.intermediate.EmployeeData;

public class UnModifiableOperations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Employee> empList = new EmployeeData().getEmpList();
		List<String> unModifySalList = empList.stream().map(Employee::getEmpName).collect(Collectors.toUnmodifiableList());
		unModifySalList.forEach(System.out::println);
		Set<String> unModifySalSet = empList.stream().map(Employee::getEmpName).collect(Collectors.toUnmodifiableSet());
		unModifySalSet.forEach(System.out::println);
		Map<Integer,String> empMap = empList.stream().collect(Collectors.toConcurrentMap(Employee::getEmpId, Employee::getEmpName));
		empMap.forEach((k,v)->System.out.println("key="+k+"-value="+v));
		Map<Integer,String> empUnmodifiableMap = empList.stream().collect(Collectors.toUnmodifiableMap(Employee::getEmpId, Employee::getEmpName));
		//empUnmodifiableMap.put(1003, "Hitiesh");
		empUnmodifiableMap.forEach((k,v)->System.out.println("key="+k+"-value="+v));

	}

}
