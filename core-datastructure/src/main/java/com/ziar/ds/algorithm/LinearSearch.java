

package com.ziar.ds.algorithm;


import com.ziar.ds.helper.Utils;

public class LinearSearch {
    public static void main(String[] args) {

        Integer[] intArray = { 20, 35, -15, 7, 55, 1, -22 };
        System.out.println("\n#### Elements in Array ####");
        Utils.print(intArray);

        System.out.println("\n#### Searching " + -15 + " element in array");
        System.out.println(linearSearch(intArray, -15));
        System.out.println("\n#### Searching " + 1 + " element in array");
        System.out.println(linearSearch(intArray, 1));
        System.out.println("\n#### Searching " + 8888 + " element in array");
        System.out.println(linearSearch(intArray, 8888));
        System.out.println("\n#### Searching " + -22 + " element in array");
        System.out.println(linearSearch(intArray, -22));

    }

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
