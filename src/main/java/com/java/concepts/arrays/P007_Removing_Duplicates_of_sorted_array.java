package com.java.concepts.arrays;

import java.util.Arrays;

public class P007_Removing_Duplicates_of_sorted_array {
    static void main() {
        int[] ia = {1, 2, 2, 2, 3, 3, 3, 3, 4};

        int j = 1;
        for (int i = 1; i < ia.length; i++) {
            if (ia[i] != ia[i - 1]) {
                ia[j] = ia[i];

                j++;
            }
        }
        System.out.println(Arrays.toString(ia));

    }
}
