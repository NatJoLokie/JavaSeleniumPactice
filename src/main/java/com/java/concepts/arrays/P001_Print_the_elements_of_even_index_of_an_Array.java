package com.java.concepts.arrays;

public class P001_Print_the_elements_of_even_index_of_an_Array {
    static void main() {

        int[] inputArr = {5, 12, 4, 21, 8, 2, 3, 7, 9, 11};

        for (int i = 0; i < inputArr.length; i++) {
            if (i % 2 == 0) {
                System.out.println(inputArr[i]);
            }
        }
    }
}
