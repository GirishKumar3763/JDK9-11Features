package com.streams.intermediate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EmployeeData {

    public List<Employee> getEmpList() {

        List<Employee> employeeList = new ArrayList<>();

        employeeList.add(new Employee(101, "Girish", 35, "Software Architect", 150000,
                Arrays.asList("Java", "Spring Boot", "Microservices", "AWS")));

        employeeList.add(new Employee(102, "Rahul", 28, "Java Developer", 75000,
                Arrays.asList("Java", "Spring Boot", "Hibernate")));

        employeeList.add(new Employee(103, "Priya", 32, "Software Tester", 110000,
                Arrays.asList("Selenium", "Java", "SQL")));

        employeeList.add(new Employee(104, "Amit", 25, "Software Tester", 55000,
                Arrays.asList("Selenium", "Manual Testing", "Jenkins")));

        employeeList.add(new Employee(105, "Sneha", 30, "Team Lead", 125000,
                Arrays.asList("Java", "Spring Boot", "AWS", "Docker")));

        employeeList.add(new Employee(106, "Kiran", 29, "Java Developer", 85000,
                Arrays.asList("Java", "Spring Boot", "Kafka")));

        employeeList.add(new Employee(107, "Anil", 40, "Project Manager", 180000,
                Arrays.asList("Agile", "JIRA", "Microservices")));

        employeeList.add(new Employee(108, "Divya", 25, "Software Tester", 60000,
                Arrays.asList("Selenium", "SQL", "Jenkins")));

        employeeList.add(new Employee(109, "Manoj", 34, "Software Tester", 115000,
                Arrays.asList("Java", "Selenium", "Automation Testing")));

        employeeList.add(new Employee(110, "Pooja", 31, "Team Lead", 135000,
                Arrays.asList("Java", "Angular", "Spring Boot", "AWS")));
        

        return employeeList;
    }
}