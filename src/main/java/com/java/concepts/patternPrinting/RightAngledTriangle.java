package com.java.concepts.patternPrinting;

public class RightAngledTriangle {
    static void main() {

        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();

        }

    }
}
