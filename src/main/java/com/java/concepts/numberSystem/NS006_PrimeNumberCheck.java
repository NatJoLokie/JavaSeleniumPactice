package com.java.concepts.numberSystem;

public class NS006_PrimeNumberCheck {

    static void main() {
        int n = 0;
        int count = 0;

        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                count = count + 1;
            }
        }

        if (n > 1 && count < 1) {
            System.out.println("Prime");
        } else {
            System.out.println("Not Prime");
        }


    }
}
