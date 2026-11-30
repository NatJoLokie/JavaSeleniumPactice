package com.java.concepts.arrays;

public class P005_Print_the_max_element_of_an_Array {
    static void main() {

        int[] inputArr = {10, 50, 12, 4, 21, 8, 2, 3, 7, 9, 11, 32};

        int max = inputArr[0];

        for (int i = 0; i < inputArr.length; i++) {

            if (inputArr[i] > max) {
                max = inputArr[i];
            }

        }
        System.out.println("Max :: " + max);

    }
}
