package com.java.concepts.prefixsum;

import java.util.Arrays;

public class P001_Prefix_Sum_Formula_SameArr {
    static void main(String[] args) {

        int[] A = {1, 2, 3, 4, 5};

        for (int i = 1; i < A.length; i++) {
            A[i] = A[i - 1] + A[i];
        }

        System.out.println(Arrays.toString(A));
    }
}
