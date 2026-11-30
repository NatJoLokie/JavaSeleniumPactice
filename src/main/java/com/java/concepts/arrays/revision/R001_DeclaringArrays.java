package com.java.concepts.arrays.revision;

import java.sql.SQLOutput;
import java.util.Arrays;

public class R001_DeclaringArrays {

    static void main() {
        int[] num = new int[5];

        num[0] = 1;
        num[1] = 2;
        num[2] = 3;
        num[3] = 4;
        num[4] = 5;

        System.out.println(Arrays.toString(num));
        System.out.println(num.length);

        for (int i = 0; i < num.length; i++) {
            num[i] = i + 1;
        }
        System.out.println(Arrays.toString(num));

        for (int n : num) {
            System.out.println(n);
        }

    }
}
