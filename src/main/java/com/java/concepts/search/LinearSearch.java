package com.java.concepts.search;

public class LinearSearch {

    static void main() {
        int[] inputArr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 11, 12, 14, 16, 19};
        int target = 14;


        for (int i = 0; i < inputArr.length; i++) {

            if (target == inputArr[i]) {
                System.out.println(i);
                System.out.println(inputArr[i]);
            }

        }

    }

}
