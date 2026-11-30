package com.java.concepts.arrays;

import java.util.Arrays;

public class P007_Moving_zeros_of_sorted_array {
    static void main() {
        int[] ia = {0, 5, 0, 2, 8, 0, 9, 0};

        int j = 0;
        for (int i = 0; i < ia.length; i++) {
            if (ia[i] != 0) {
                int temp = ia[i];
                ia[i] = ia[j];
                ia[j] = temp;
                j++;
            }
        }
        System.out.println(Arrays.toString(ia));

    }
}
