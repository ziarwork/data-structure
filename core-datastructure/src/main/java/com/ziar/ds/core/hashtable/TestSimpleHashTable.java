

package com.ziar.ds.core.hashtable;

import com.ziar.ds.helper.model.Employee;

public class TestSimpleHashTable {

    /**
     * @param args
     */
    public static void main(String[] args) {
        Employee jane = new Employee("Jane", "Jones", 123);
        Employee john = new Employee("John", "Doe", 4567);
        Employee mary = new Employee("Mary", "Smith", 22);
        Employee mike = new Employee("Mike", "Wilson", 3245);

        SimpleHashTable simpleHashTable = new SimpleHashTable();
        System.out.println("\n#### Adding elements to Hashtable ####");
        simpleHashTable.put("Jones", jane);
        simpleHashTable.put("John", john);
        simpleHashTable.put("Smith", mary);
        simpleHashTable.put("wilson", mike);

        simpleHashTable.printHashTable();

        System.out.println("\n#### read an element from Hashtable ####");
        System.out.println(simpleHashTable.get("wilson"));
    }

}
