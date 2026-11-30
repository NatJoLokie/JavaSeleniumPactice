package com.java.concepts.arrays;

import java.util.Arrays;

public class P006_Print_the_schuffle_merge_array_en {
    static void main() {
//                  0  1  2  3  4  5
//        int[] ia = {2, 5, 1, 3, 4, 7};
        int[] ia = {1, 2, 3, 4, 4, 3, 2, 1};

        int n = 4;

        int[] oa = new int[ia.length];

        for (int i = 0; i < n; i++) {
            oa[i * 2] = ia[i];
            oa[i * 2 + 1] = ia[n + i];

        }


        System.out.println(Arrays.toString(oa));


    }
}
