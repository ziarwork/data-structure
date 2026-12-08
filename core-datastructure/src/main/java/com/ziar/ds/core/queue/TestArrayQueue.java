

package com.ziar.ds.core.queue;


import com.ziar.ds.helper.model.Employee;

public class TestArrayQueue {

    public static void main(String[] args) {
        ArrayQueue queue = new ArrayQueue(10);

        queue.add(new Employee("Jane", "Jones", 123));
        queue.add(new Employee("John", "Doe", 4567));
        queue.add(new Employee("Mary", "Smith", 22));
        queue.add(new Employee("Mike", "Wilson", 3245));

        queue.printQueue();
        System.out.println("Peeked : " + queue.peek());
        System.out.println("Peeked : " + queue.peek());
        System.out.println("Removed : " + queue.remove());
        System.out.println("Peeked : " + queue.peek());
        Employee bill = new Employee("Bill", "Taylor", 897);
        System.out.println("Add : " + bill);
        queue.add(bill);
        queue.printQueue();
    }
}
