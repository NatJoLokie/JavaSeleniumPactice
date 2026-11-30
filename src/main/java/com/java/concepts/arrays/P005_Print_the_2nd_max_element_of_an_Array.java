package com.java.concepts.arrays;

public class P005_Print_the_2nd_max_element_of_an_Array {
    static void main() {

        int[] inputArr = {32, 4, 21, 8, 2, 32, 7, 9, 21, 32, 21};

        int max = Integer.MIN_VALUE;

        for (int i = 0; i < inputArr.length; i++) {
            if (inputArr[i] > max) {
                max = inputArr[i];
            }
        }
        System.out.println("Max is : " + max);

        int ndMax = Integer.MIN_VALUE;

        for (int i = 0; i < inputArr.length; i++) {
            if (inputArr[i] > ndMax && inputArr[i] < max) {
                ndMax = inputArr[i];
            }
        }
        System.out.println("IInd Max is : " + ndMax);


    }
}
