

package com.ziar.ds.core.searching;


public class LinearSearch {

    public static int linearSearch(Integer[] input, int value) {
        for (int i = 0; i < input.length; i++) {
            if (input[i] == value) {
                System.out.println(value + " element found in array");
                return i;
            }
        }
        System.out.println(value + " element not found in array");
        return -1;
    }
}
