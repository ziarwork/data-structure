package com.ziar.ds.sorting;

import com.ziar.ds.helper.Utils;

/**
 * Important points about Bubble Sort
 * - It is an in-place algorithm.
 * - Complexity is O(n^2) - quadratic time complexity.
 * - Performance degrade with increase in number of element to be sorted.
 */
public class BubbleSort {

  /**
   * @param args
   */
  public static void main(String[] args) {


    System.out.println("\n#### Elements in Array before sort ####");
    final Integer[] intArray = {20, 35, -15, 7, 55, 1, -22};
    Utils.print(intArray);

    System.out.println("\n#### Bubble Sort Started ####");
    for (int lastUnSortedIndex = intArray.length - 1; lastUnSortedIndex > 0; lastUnSortedIndex--) {
      for (int i = 0; i < lastUnSortedIndex; i++) {
        if (intArray[i] > intArray[i + 1]) {
          Utils.swap(intArray, i, i + 1);
        }
        System.out.println("Elements in Array");
        Utils.print(intArray);
      }
    }

    System.out.println("\n#### Elements in Array after BubbleSort ####");
    Utils.print(intArray);
    System.out.println("\n#### Bubble Sort Done ####");
  }

}
