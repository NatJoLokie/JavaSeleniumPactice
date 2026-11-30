package com.java.concepts.arrays;

import java.util.Arrays;

public class P010_Add_two_arrays {
    static void main() {
        int[] a = {1, 5, 6, 7, 8};
        int[] b = {2, 3, 4};

        for (int i = 0; i < b.length; i++) {
            a[i] = a[i] + b[i];
        }
        System.out.println(Arrays.toString(a));
    }
}
