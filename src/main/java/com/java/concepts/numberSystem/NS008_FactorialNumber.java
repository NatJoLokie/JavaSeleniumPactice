package com.java.concepts.numberSystem;

public class NS008_FactorialNumber {
    static void main() {

        int n = 5;
        int fact = 1;

        for (int i = 2; i <= n; i++) {
            fact = fact * i;
        }
        System.out.println(fact);

    }
}
