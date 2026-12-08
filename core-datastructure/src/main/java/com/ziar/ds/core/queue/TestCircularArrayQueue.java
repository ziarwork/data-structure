

package com.ziar.ds.core.queue;


import com.ziar.ds.helper.model.Employee;

public class TestCircularArrayQueue {

    public static void main(String[] args) {
        ArrayCircularQueue queue = new ArrayCircularQueue(10);

        queue.add(new Employee("Jane", "Jones", 123));
        queue.add(new Employee("John", "Doe", 4567));
        queue.add(new Employee("Mary", "Smith", 22));
        queue.add(new Employee("Mike", "Wilson", 3245));

        queue.printQueue();
        System.out.println("Peeked : " + queue.peek());
        System.out.println("Peeked : " + queue.peek());
        System.out.println("Removed : " + queue.remove());
        System.out.println("Removed : " + queue.remove());
        System.out.println("Removed : " + queue.remove());
        queue.add(new Employee("Steve", "Johnson", 9249));
        Employee bill = new Employee("Bill", "Taylor", 897);
        System.out.println("Add : " + bill);
        queue.add(bill);
        queue.printQueue();
    }
}
