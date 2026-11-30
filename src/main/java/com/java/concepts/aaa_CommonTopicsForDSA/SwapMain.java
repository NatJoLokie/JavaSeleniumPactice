package com.java.concepts.aaa_CommonTopicsForDSA;

import java.util.Arrays;

public class SwapMain {

    static void main() {
        int a = 3;
        int b = 7;

        System.out.println("Before Swap :: a= " + a + " : b=" + b);

//        int temp = a;
//        a = b;
//        b = temp;

        a = a + b;
        System.out.println(a);

        b = a - b;
        System.out.println(b);
        a = a - b;
        System.out.println(a);

        System.out.println("After Swap :: a= " + a + " : b=" + b);

        int[] ints = printNumbers(5);

        System.out.println(Arrays.toString(ints));

    }

    public static int[] printNumbers(int n) {
        // Count upward and store each value in order
        int[] result = new int[n];
        for (int i = 1; i <= n; i++) {
            result[i - 1] = i;
        }
        return result;
    }

}
