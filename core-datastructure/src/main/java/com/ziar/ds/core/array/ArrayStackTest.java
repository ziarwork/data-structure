

package com.ziar.ds.core.array;


import com.ziar.ds.helper.model.Employee;

public class ArrayStackTest {

    public static void main(String[] args) {
        ArrayStack stack = new ArrayStack(10);

        stack.push(new Employee("Jane", "Jones", 123));
        stack.push(new Employee("John", "Doe", 4567));
        stack.push(new Employee("Mary", "Smith", 22));
        stack.push(new Employee("Mike", "Wilson", 3245));

        stack.printStack();
        System.out.println("Peeked : " + stack.peek());
        System.out.println("Peeked : " + stack.peek());
        System.out.println("Poped : " + stack.pop());
        System.out.println("Peeked : " + stack.peek());
        stack.printStack();
    }

}
