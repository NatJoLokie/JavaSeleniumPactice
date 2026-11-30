package com.java.concepts.arrays;

import java.util.Arrays;

public class P008_Right_rotation_of_array_k_times {
    static void main() {
        int[] ia = {1, 2, 3, 4, 5, 6, 7};
//        int k = 1; // op = {7,1,2,3,4,5,6}
//        int k = 3; //   op = {5,6,7,1,2,3,4}
//        int k = 4; //  op = {4,5,6,7,1,2,3}
//        int k = 100; //  op = {6,7,1,2,3,4,5}
        int k = 10; //  op = {6,7,1,2,3,4,5}

//        System.out.println(Arrays.toString(ia));
//
        k = k % ia.length;
        System.out.println(ia.length);
        System.out.println(k);

        int l = ia.length - k;
        int r = ia.length - 1;
        System.out.print("l : " + l);
        System.out.println(" r : " + r);
        while (l < r) {
            int temp = ia[l];
            ia[l] = ia[r];
            ia[r] = temp;
            l++;
            r--;
        }
        System.out.println(Arrays.toString(ia));

        int l1 = 0;
        int r1 = (ia.length - 1) - k;

        System.out.print("l1 : " + l1);
        System.out.println(" r1 : " + r1);
        while (l1 < r1) {
            int temp = ia[l1];
            ia[l1] = ia[r1];
            ia[r1] = temp;
            l1++;
            r1--;
        }
        System.out.println(Arrays.toString(ia));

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
