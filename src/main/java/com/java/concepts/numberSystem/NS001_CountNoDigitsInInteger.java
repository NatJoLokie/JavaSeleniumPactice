package com.java.concepts.numberSystem;

import java.util.Arrays;

public class NS001_CountNoDigitsInInteger {

    static void main() {

        int count = 0;
        int n = 1234567;
        int sum = 0;
        int i = 0;

        while (n > 0) {
            i = n % 10;
            System.out.println(i);
            count = count + 1;
            sum = sum + i;
            n = n / 10;
            System.out.println(n);
        }
        System.out.println();
        System.out.println(count);
        System.out.println();
        System.out.println(sum);


    }
}
