

package com.ziar.ds.core.list.linked.singly;


import com.ziar.ds.helper.model.Employee;

/**
 * Singly Linked list for Employee
 * 
 * @author ziarwork
 *
 */
public class EmployeeLinkedList {

    private EmployeeNode head;
    private int size;

    public void addToFront(Employee employee) {
        EmployeeNode node = new EmployeeNode(employee);
        node.setNext(head);
        head = node;
        size++;
    }

    public EmployeeNode removeFromFront() {

        if (isEmpty()) {
            return null;
        }
        EmployeeNode deletedNode = head;
        head = head.getNext();
        size--;
        deletedNode.setNext(null);
        return deletedNode;

    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public void printList() {
        System.out.println("\n#### Printing Full LinkedList ####");
        EmployeeNode current = head;
        System.out.print("HEAD -> ");
        while (current != null) {
            System.out.print(current);
            System.out.print(" -> ");
            current = current.getNext();
        }
        System.out.println(current);
    }

}
