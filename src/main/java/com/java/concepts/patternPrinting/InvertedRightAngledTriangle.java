package com.java.concepts.patternPrinting;

public class InvertedRightAngledTriangle {
    static void main() {
        int n = 5;
        for (int i = n; i >= 1; i--) {
//            System.out.println(i);
            for (int j = 1; j <= i; j++) {
                System.out.print(j+" * ");
            }
            System.out.println();
        }
    }
}
