package com.java.concepts.arrays;

import java.util.Arrays;

public class P008_Rotation_of_array {
    static void main() {
        int[] ia = {1, 2, 3, 4, 5};

//        int ial = ia.length - 1;
//        ia[ial] = ia[0];
        int temp = ia[0];

        for (int i = 0; i < ia.length - 1; i++) {
            ia[i] = ia[i + 1];

        }
        ia[ia.length - 1] = temp;
        System.out.println(Arrays.toString(ia));


    }
}
