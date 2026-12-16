package com.ziar.ds.core.searching;

import com.ziar.ds.helper.Utils;

import static com.ziar.ds.core.searching.LinearSearch.linearSearch;

public class LinearSearchTest {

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

}
