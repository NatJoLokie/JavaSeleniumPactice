package com.java.concepts.arrays;

public class P002_Print_the_2digit_elements_of_an_Array {
    static void main() {

        int[] inputArr = {5, 12, 4, 21, 8, 2, 3, 7, 9, 11, 99, 121};

        for (int i = 0; i < inputArr.length; i++) {
            if (inputArr[i] > 9 && inputArr[i] < 100) {
                System.out.println(inputArr[i]);
            }
        }
    }
}
