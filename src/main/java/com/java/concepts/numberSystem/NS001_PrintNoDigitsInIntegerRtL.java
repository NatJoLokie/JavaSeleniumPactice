package com.java.concepts.numberSystem;

public class NS001_PrintNoDigitsInIntegerRtL {

    static void main() {

        int n = 1234567;

        while (n > 0) {
            int d = n % 10;
            System.out.println(d);
            n = n / 10;
        }

    }
}
