package com.java.concepts.arrays;

public class P003_Print_the_sum_even_elements_of_an_Array {
    static void main() {

        int[] inputArr = {5, 12, 4, 21, 8, 2, 3, 7, 9, 11};
        int sum = 0;

        for (int i = 0; i < inputArr.length; i++) {
            if (inputArr[i] % 2 == 0) {
                sum = sum + inputArr[i];
            }
        }
        System.out.println("Sum of the array is :: " + sum);
    }
}
