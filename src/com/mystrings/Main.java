/**
 * Java program to reverse vowels of a String.
 */

package com.mystrings;

import java.util.Arrays;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Creating a String object.
        String myString = "youcandoit";

        // Calling method removeVowels().
        reverseVowels(myString);

    }

    // Method to remove vowels from the String
    public static void reverseVowels(String str) {

        // Creating an array of characters.
        char[] array = str.toCharArray();

        // Indexes to iterate through the array.
        int i = 0;
        int j = str.length() - 1;

        // Iterating through the array.
        while (i < j) {

            // Checking characters.
            while(array[i] != 'a' && array[i] != 'e' && array[i] != 'i' && array[i] != 'o' && array[i] != 'u' &&
                    array[i] != 'A' && array[i] != 'E' && array[i] != 'I' && array[i] != 'O' && array[i] != 'U') {

                // Incrementing i.
                i++;
            }

            while (array[j] != 'a' && array[j] != 'e' && array[j] != 'i' && array[j] != 'o' && array[j] != 'u' &&
                    array[j] != 'A' && array[j] != 'E' && array[j] != 'I' && array[j] != 'O' && array[j] != 'U') {

                // Decrementing j.
                j--;
            }

            if(i >= j) {
                break;
            }

            // Swapping elements.

            // Temporal character.
            char ch = array[i];

            // Assigning new values to elements of array in reverse.
            array[i] = array[j];
            array[j] = ch;

            // Incrementing i.
            i++;

            // Decrementing j.
            j--;

        }

        // Printing reversed consonants of array.
        for(char ch : array) {
            System.out.print(ch); //Output: yiocanduot

        }
    }
}