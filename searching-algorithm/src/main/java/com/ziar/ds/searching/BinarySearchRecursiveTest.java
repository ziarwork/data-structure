package com.ziar.ds.searching;

import com.ziar.ds.helper.Utils;

import static com.ziar.ds.searching.BinarySearchRecursive.recursiveBinarySearch;

public class BinarySearchRecursiveTest {

    public static void main(String[] args) {

        Integer[] intArray = { -22, -15, 1, 7, 20, 35, 55 };
        System.out.println("\n#### Elements in Array ####");
        Utils.print(intArray);

        System.out.println("\n#### Binary Search " + -15 + " element in array");
        System.out.println(recursiveBinarySearch(intArray, -15));
        System.out.println("\n#### Binary Search " + 1 + " element in array");
        System.out.println(recursiveBinarySearch(intArray, 35));
        System.out.println("\n#### Binary Search " + 8888 + " element in array");
        System.out.println(recursiveBinarySearch(intArray, 8888));
        System.out.println("\n#### Binary Search " + -22 + " element in array");
        System.out.println(recursiveBinarySearch(intArray, 22));

    }
}
