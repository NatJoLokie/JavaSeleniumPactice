package com.java.concepts.numberSystem;

public class NS005_SumOfDivisorsOfANumber {

    static void main() {
        int n = 12;
        int sum = 0;

        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                sum = sum + i;
                System.out.print(i + " ");
            }
        }
        System.out.println();
        System.out.println("-------");
        System.out.println(sum);

    }
}
