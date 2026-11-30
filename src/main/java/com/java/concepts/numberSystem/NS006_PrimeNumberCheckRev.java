package com.java.concepts.numberSystem;

public class NS006_PrimeNumberCheckRev {

    static void main() {
        int n = 100;
        boolean pN = false;
        if (n < 1) {
            pN = false;
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                pN = false;
                break;
            } else {
                pN = true;
            }
        }
        System.out.println(pN);


    }
}
