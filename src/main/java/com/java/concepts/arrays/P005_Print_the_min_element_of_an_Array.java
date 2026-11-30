package com.java.concepts.arrays;

public class P005_Print_the_min_element_of_an_Array {
    static void main() {

        int[] inputArr = {1, 5, 12, 4, 21, 8, 2, 3, 7, 9, 11, 0};

        int min = inputArr[0];

        for (int i = 0; i < inputArr.length; i++) {
            if (inputArr[i] < min) {
                min = inputArr[i];
            }
        }
        System.out.println("Min :: " + min);

    }
}
