

package com.ziar.ds.core.list.linked.doubly;


import com.ziar.ds.helper.model.Employee;


public class TestDoublyLinkedList {

    public static void main(String[] args) {

        Employee jane = new Employee("Jane", "Jones", 123);
        Employee john = new Employee("John", "Doe", 4567);
        Employee mary = new Employee("Mary", "Smith", 22);
        Employee mike = new Employee("Mike", "Wilson", 3245);

        EmployeeDoublyLinkedList doublyLinkedList = new EmployeeDoublyLinkedList();

        System.out.println("\n#### Checking if DoublyLinkedList is empty ####");
        System.out.println(doublyLinkedList.isEmpty());

        System.out.println("\n#### Adding elements to DoublyLinkedList ####");
        doublyLinkedList.addToFront(jane);
        doublyLinkedList.addToFront(john);
        doublyLinkedList.addToFront(mary);
        doublyLinkedList.addToFront(mike);

        System.out.println("\n#### Checking if DoublyLinkedList is empty ####");
        System.out.println(doublyLinkedList.isEmpty());
        doublyLinkedList.printList();
        System.out.println(doublyLinkedList.getSize());

        System.out.println("\n#### Adding elements to Tail ####");
        // Add to tail
        Employee bill = new Employee("Bill", "End", 3245);
        doublyLinkedList.addToTail(bill);
        doublyLinkedList.printList();
        System.out.println("\n#### Printing size of the DoublyLinkedList ####");
        System.out.println(doublyLinkedList.getSize());

        System.out.println("\n#### Removing an element from the front ####");
        // Remove from Front
        doublyLinkedList.removeFromFront();
        doublyLinkedList.printList();
        System.out.println("\n#### Printing size of the DoublyLinkedList ####");
        System.out.println(doublyLinkedList.getSize());

        System.out.println("\n#### Removing an element from the tail ####");
        // Remove from Tail
        doublyLinkedList.removeFromTail();
        doublyLinkedList.printList();
        System.out.println("\n#### Printing size of the DoublyLinkedList ####");
        System.out.println(doublyLinkedList.getSize());

    }
}
