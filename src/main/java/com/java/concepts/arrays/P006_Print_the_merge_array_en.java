package com.java.concepts.arrays;

import java.util.Arrays;

public class P006_Print_the_merge_array_en {
    static void main() {

        int[] ia = {1, 2, 1};
        int ial = ia.length;

        int[] oa = new int[ial * 2];
        System.out.println("ial :: " + ial);

        for (int i = 0; i < ial; i++) {

            oa[i] = ia[i];
            oa[i + ial] = ia[i];

        }


        System.out.println(Arrays.toString(oa));
    }
}
