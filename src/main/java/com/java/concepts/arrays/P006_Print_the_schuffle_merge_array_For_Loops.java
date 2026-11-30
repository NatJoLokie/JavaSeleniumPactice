package com.java.concepts.arrays;

import java.util.Arrays;

public class P006_Print_the_schuffle_merge_array_For_Loops {
    static void main() {
//                  0  1  2  3  4  5
//        int[] ia = {2, 5, 1, 3, 4, 7};
        int[] ia = {1, 2, 3, 4, 4, 3, 2, 1};


        int n = 4;

        int[] oa = new int[ia.length];

        int i = 0;
        int j = 0;
        while (i < ia.length) {
            oa[i] = ia[j];
            i += 2;
            j++;
        }
        int k = 1;
        int l = n;
        while (k < ia.length) {
            oa[k] = ia[l];
            k += 2;
            l++;
        }

        System.out.println(Arrays.toString(oa));


    }
}
