/**
 *  Java program to use add(int index, value) method of LinkedList.
 */

package com.mylists;

import java.util.LinkedList;
import java.util.List;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Creating a LinkedList instance.
        List<Double> myList = new LinkedList<>();

        // Adding elements to myList.
        myList.add(5.0);
        myList.add(3.2);
        myList.add(1.7);
        myList.add(2.9);

        // Printing values of myList to console.
        System.out.println("List values: " + myList); // Output: List values: [5.0, 3.2, 1.7, 2.9]

        // Adding value to index 2.
        myList.add(2, 9.8);

        // Printing values of myList to console.
        System.out.println("List values: " + myList); // Output: List values: [5.0, 3.2, 9.8, 1.7, 2.9]

    }
}
