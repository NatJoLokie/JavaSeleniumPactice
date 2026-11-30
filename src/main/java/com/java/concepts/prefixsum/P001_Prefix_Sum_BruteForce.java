package com.java.concepts.prefixsum;

import java.util.Arrays;

public class P001_Prefix_Sum_BruteForce {
    static void main(String[] args) {
//                  0  1  2  3   4  5
        int[] ia = {1, 5, 3, 9, -1, 2};
        int[][] qa = {{0, 3}, {1, 4}, {2, 2}};
        int[] oa = new int[qa.length];

        int i = 0;

        while (i < qa.length) {
            int l = qa[i][0];
            int r = qa[i][1];

            int sum = 0;
            for (int j = l; j <= r; j++) {
                sum = sum + ia[j];
            }

            oa[i] = sum;
            i++;
        }

        System.out.println(Arrays.toString(oa));

    }
}
