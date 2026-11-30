package com.java.concepts.arrays;

public class P003_Print_the_sum_elements_of_an_Array {
    static void main() {

        int[] inputArr = {1, 2, 3, 4, 5};
        int sum = 0;
        int avg;

        for (int i = 0; i < inputArr.length; i++) {
            sum = sum + inputArr[i];
        }
        avg = sum / inputArr.length;
        System.out.println(sum);
        System.out.println(avg);

    }
}
