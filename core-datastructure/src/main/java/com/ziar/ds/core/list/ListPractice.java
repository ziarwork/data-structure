package com.ziar.ds.core.list;

import com.ziar.ds.helper.model.Employee;

import java.util.ArrayList;
import java.util.List;

public class ListPractice {
	public static void main(String[] args) {

        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(new Employee("Jane", "Jones", 123));
        employeeList.add(new Employee("John", "Doe", 4567));
        employeeList.add(new Employee("Mary", "Smith", 22));
        employeeList.add(new Employee("Mike", "Wilson", 3245));

        System.out.println("\n#### Printing Full List ####");
        employeeList.forEach(System.out::println);

        System.out.println("\n#### Retrieving element at index 1 ####");
        System.out.println(employeeList.get(1));

        System.out.println("\n#### Checking if list is empty ####");
        System.out.println(employeeList.isEmpty());

        System.out.println("\n#### Adding new element at index 1 ####");
        employeeList.set(1, new Employee("John", "Adams", 4568));
        System.out.println("\n#### Printing Full List ####");
        employeeList.forEach(System.out::println);

        System.out.println("\n#### Printing size of the List ####");
        System.out.println(employeeList.size());

        System.out.println("\n#### Adding new element at index 3 ####");
        employeeList.add(3, new Employee("John", "Doe", 4567));
        System.out.println("\n#### Printing Full List ####");
        employeeList.forEach(System.out::println);

        System.out.println("\n#### Printing Full List using for loop ####");
        Employee[] employeeArray = employeeList.toArray(new Employee[employeeList.size()]);
        for (Employee employee: employeeArray) {
            System.out.println(employee);
        }

        System.out.println("\n#### Checking if list Contain Employee Mary Smith ####");
        System.out.println(employeeList.contains(new Employee("Mary", "Smith", 22)));

        System.out.println("\n#### Checking if list Contain Employee John Doe ####");
        System.out.println(employeeList.indexOf(new Employee("John", "Doe", 4567)));

        System.out.println("\n#### Removing an element at index 2 ####");
        employeeList.remove(2);

        System.out.println("\n#### Printing Full List ####");
        employeeList.forEach(System.out::println);

    }
}