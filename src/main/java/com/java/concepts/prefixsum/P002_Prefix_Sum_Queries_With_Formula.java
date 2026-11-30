package com.java.concepts.prefixsum;

import java.util.Arrays;

public class P002_Prefix_Sum_Queries_With_Formula {
    static void main(String[] args) {
//                  0  1  2  3   4  5
        int[] ia = {1, 5, 3, 9, -1, 2};
        int[][] qa = {{0, 3}, {1, 4}, {2, 2}};
        int[] oa = new int[qa.length];

        int[] prefixed = prefixSum(ia);
        System.out.println(Arrays.toString(prefixed));

        for (int i = 0; i < qa.length; i++) {
            int l = qa[i][0];
            int r = qa[i][1];

            if (l == 0) {
                oa[i] = prefixed[r];
            } else {
                oa[i] = prefixed[r] - prefixed[l - 1];
            }
        }
        System.out.println(Arrays.toString(oa));
    }

    public static int[] prefixSum(int[] ia) {
        int[] pfsa = new int[ia.length];
        pfsa[0] = ia[0];
        for (int i = 1; i < ia.length; i++) {
            pfsa[i] = pfsa[i - 1] + ia[i];
        }
        System.out.println(Arrays.toString(pfsa));
        return pfsa;
    }
}
