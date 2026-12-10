

package com.ziar.ds.core.list.linked.singly;


import com.ziar.ds.helper.model.Employee;

public class TestSinglyLinkedList {

    public static void main(String[] args) {

        Employee jane = new Employee("Jane", "Jones", 123);
        Employee john = new Employee("John", "Doe", 4567);
        Employee mary = new Employee("Mary", "Smith", 22);
        Employee mike = new Employee("Mike", "Wilson", 3245);

        EmployeeLinkedList employeeLinkedList = new EmployeeLinkedList();

        System.out.println("\n#### Checking if LinkedList is empty ####");
        System.out.println(employeeLinkedList.isEmpty());

        System.out.println("\n#### Adding elements to LinkedList ####");
        employeeLinkedList.addToFront(jane);
        employeeLinkedList.addToFront(john);
        employeeLinkedList.addToFront(mary);
        employeeLinkedList.addToFront(mike);

        System.out.println("\n#### Checking if LinkedList is empty ####");
        System.out.println(employeeLinkedList.isEmpty());
        employeeLinkedList.printList();
        System.out.println("\n#### Printing size of the LinkedList ####");
        System.out.println(employeeLinkedList.getSize());

        System.out.println("\n#### Removing an element from the front ####");
        employeeLinkedList.removeFromFront();
        employeeLinkedList.printList();
        System.out.println("\n#### Printing size of the LinkedList ####");
        System.out.println(employeeLinkedList.getSize());
    }
}
