package com.java.concepts.arrays;

import java.util.Arrays;

public class P009_Merge_two_sorted_arrays {
    static void main() {
//        int[] a = {1, 3, 5};
        int[] a = {1, 5, 6};
//        int[] b = {2, 4, 6};
        int[] b = {2, 3, 4};

        int len = a.length + b.length;
        int[] oa = new int[len];
        System.out.println(len);

        for (int i = 0; i < a.length; i++) {
            oa[i * 2] = a[i];        //0 2 4
            oa[i * 2 + 1] = b[i];   // 1 3 5
        }
        System.out.println(Arrays.toString(oa));
        Arrays.sort(oa);
        System.out.println(Arrays.toString(oa));
    }
}
