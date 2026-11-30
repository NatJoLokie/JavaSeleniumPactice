package com.java.concepts.arrays;

import java.util.Arrays;

public class P009_Merge_two_arrays_in_sorted {
    static void main() {
        int[] a = {2, 4, 8, 10, 11, 12};
        int[] b = {1, 3, 9};
//        int[] a = {1, 5, 6};
//        int[] b = {2, 3, 4};

        int len = a.length + b.length;
        int[] oa = new int[len];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < a.length && j < b.length) {
            if (a[i] < b[j]) {
                oa[k] = a[i];
                i++;
            } else {
                oa[k] = b[j];
                j++;
            }
            k++;
        }

        while (i < a.length) {
            oa[k] = a[i];
            i++;
            k++;
        }

        // Copy remaining elements from array b
        while (j < b.length) {
            oa[k] = b[j];
            j++;
            k++;
        }


        System.out.println(Arrays.toString(oa));
    }
}
