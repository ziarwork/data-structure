

package com.ziar.ds.core.hashtable;


import com.ziar.ds.helper.model.Employee;

public class SimpleHashTable {

    private Employee[] hashtable;

    public SimpleHashTable() {
        hashtable = new Employee[10];
    }

    public void put(String key, Employee employee) {
        int hashKey = hashKey(key);
        if (hashtable[hashKey] != null) {
            System.out.println("There is already an Employee at hashkey position " + hashKey + " with key " + key);
        } else {
            hashtable[hashKey] = employee;
        }
    }

    public Employee get(String key) {
        int hashKey = hashKey(key);
        return hashtable[hashKey];
    }

    public int hashKey(String key) {
        return key.length() % hashtable.length;
    }

    public void printHashTable() {
        System.out.println("\n#### Printing Full Hashtable ####");
        for (int i = 0; i < hashtable.length; i++) {
            System.out.println(hashtable[i]);
        }
    }
}
