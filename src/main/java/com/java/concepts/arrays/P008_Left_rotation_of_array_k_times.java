package com.java.concepts.arrays;

import java.util.Arrays;

public class P008_Left_rotation_of_array_k_times {
    static void main() {
        int[] ia = {1, 2, 3, 4, 5, 6, 7};
        System.out.println(Arrays.toString(ia));
//        int k = 1; // op = {2,3,4,5,6,7,1}
        int k = 2; // op = {3,4,5,6,7,1,2}
//        int k = 3; //   op = {4,5,6,7,1,2,3}
//        int k = 4; //  op = {5,6,7,1,2,3,4}
//        int k = 6; //  op = {5,6,7,1,2,3,4}
//        int k = 100; //  op = {3,4,5,6,7,1,2} // 100 % 2 = 2

//
        k = k % ia.length;
//        System.out.println(k);
//  Reverse first half up to k-1
        int l = 0;
        int r = k - 1;
        while (l < r) {
            int temp = ia[l];
            ia[l] = ia[r];
            ia[r] = temp;
            l++;
            r--;
        }
        System.out.println(Arrays.toString(ia));

//  Reverse 2nd half from k
        int l1 = k;
        int r1 = ia.length - 1;
        while (l1 < r1) {
            int temp = ia[l1];
            ia[l1] = ia[r1];
            ia[r1] = temp;
            l1++;
            r1--;
        }
        System.out.println(Arrays.toString(ia));

// Reverse the whole array
        int l2 = 0;
        int r2 = ia.length - 1;
        while (l2 < r2) {
            int temp = ia[l2];
            ia[l2] = ia[r2];
            ia[r2] = temp;
            l2++;
            r2--;
        }
        System.out.println(Arrays.toString(ia));

    }

}
