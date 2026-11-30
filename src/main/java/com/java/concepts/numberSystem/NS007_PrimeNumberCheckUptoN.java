package com.java.concepts.numberSystem;

import java.util.ArrayList;
import java.util.List;

public class NS007_PrimeNumberCheckUptoN {

    static void main() {
        int n = 10;
        List<Integer> op = new ArrayList<>();

        if (n > 1) {
            for (int i = 2; i <= n; i++) {
                if (primeNoCheck(i)) {
                    op.add(i);
                }
            }
            System.out.println(op.toString());

        } else {
            System.out.println("The Number " + n + " is not Prime");
        }


    }

    public static boolean primeNoCheck(int n) {
        boolean pN = false;
        int count = 0;
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                count += 1;
                break;
            }
        }

        if (n > 1 && count < 1) {
            pN = true;
        } else {
            pN = false;
        }
        return pN;
    }
}
