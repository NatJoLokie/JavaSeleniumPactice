package com.java.concepts.arrays.revision;

import java.sql.SQLOutput;

public class R001_Parity {
    static void main() {
        int n = 10;
        String parity = "odd";

        int sum = 0;

        if (n != 0) {
            if (parity.equals("even")) {
                System.out.println("Even");
                for (int i = 0; i <= n; i++) {
                    if (i % 2 == 0) {
                        sum += i;
                    }
                }
            } else {
                System.out.println("Odd");
                for (int i = 0; i <= n; i++) {
                    if (i % 2 != 0) {
                        sum += i;
                    }
                }
            }
        } else {
            System.out.println("Number" + n + "is 0");
        }

        System.out.println(sum);
    }
}
