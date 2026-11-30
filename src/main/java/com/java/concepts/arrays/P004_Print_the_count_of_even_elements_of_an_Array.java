package com.java.concepts.arrays;

public class P004_Print_the_count_of_even_elements_of_an_Array {
    static void main() {

        int[] inputArr = {5, 12, 4, 21, 8, 2, 3, 7, 9, 11};
        int evenCount = 0;

        for (int i = 0; i < inputArr.length; i++) {
            if (inputArr[i] % 2 == 0) {
                evenCount++;
            }
        }
        System.out.println("even count of the array is :: " + evenCount);
    }
}
