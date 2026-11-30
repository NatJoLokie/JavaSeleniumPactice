package com.java.concepts.arrays;

import java.util.Arrays;

public class P006_Print_the_merge_array_en_2Loops {
    static void main() {

        int[] ia = {1, 2, 1};
        int ial = ia.length;

        int[] oa = new int[ial * 2];
        System.out.println("ial :: " + ial);

        int i = 0;
        while (i < ial) {
            oa[i] = ia[i];
            i++;
        }

        int j = ial;
        int k = 0;
        while (j < oa.length) {
            oa[j] = ia[k];
            j++;
            k++;
        }


        System.out.println(Arrays.toString(oa));
    }
}
