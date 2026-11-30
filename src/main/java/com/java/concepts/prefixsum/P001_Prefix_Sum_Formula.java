package com.java.concepts.prefixsum;

import java.util.Arrays;

public class P001_Prefix_Sum_Formula {
    static void main(String[] args) {

        int[] ia = {10, 32, 6, 12, 20, 1};

        int[] pfsa = new int[ia.length];

        pfsa[0] = ia[0];

        for (int i = 1; i < ia.length; i++) {
            pfsa[i] = pfsa[i - 1] + ia[i];
        }

        System.out.println(Arrays.toString(pfsa) );

    }
}
