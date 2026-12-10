package com.ziar.ds.core.list;

import com.ziar.ds.helper.model.Employee;

import java.util.List;
import java.util.Vector;

public class VectorPractice {

    public static void main(String[] args) {
        List<Employee> employeeList = new Vector<>();

        employeeList.add(new Employee("Jane", "Jones", 123));
        employeeList.add(new Employee("John", "Doe", 4567));
        employeeList.add(new Employee("Mary", "Smith", 22));
        employeeList.add(new Employee("Mike", "Wilson", 3245));

        System.out.println("\n#### Printing Full Vector List ####");
        employeeList.forEach(System.out::println);
    }
}
