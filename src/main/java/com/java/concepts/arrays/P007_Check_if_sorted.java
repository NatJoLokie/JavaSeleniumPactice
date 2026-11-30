package com.java.concepts.arrays;

import java.util.Arrays;

public class P007_Check_if_sorted {
    static void main() {

        int[] ia = {10, 20, 30, 40, 50};

        for (int i = 0; i < ia.length-1; i++) {

            if (ia[i] > ia[i + 1]) {
                System.out.println(false);
            } else {
                System.out.println(true);
            }

        }

    }
}
