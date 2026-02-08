package com.yurii.pavlenko;

/**
 * ArrayTailOperations: Demonstrates indexing and basic arithmetic
 * at the end of a fixed-size array.
 */
public class ArrayTailOperations {
    public static void main(String[] args) {
        // Defining the size and creating the array
        int n = 80;
        int[] a = new int[n];

        // Assigning values using indices relative to the end (n)
        // Last element
        a[n - 1] = 5;

        // Second to last element
        a[n - 2] = 7;

        // Third to last element: sum of the two preceding ones
        a[n - 3] = a[n - 1] + a[n - 2];

        // Displaying the last three elements
        System.out.println("Element a[n-3]: " + a[n - 3]);
        System.out.println("Element a[n-2]: " + a[n - 2]);
        System.out.println("Element a[n-1]: " + a[n - 1]);
    }
}