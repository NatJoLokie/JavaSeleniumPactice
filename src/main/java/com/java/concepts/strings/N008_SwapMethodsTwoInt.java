package com.java.concepts.strings;

public class N008_SwapMethodsTwoInt {

    static void main() {
        swap(5, 7);
        System.out.println();
    }

    public static void swap(int a, int b) {
        int temp = a;
        a = b;
        b = temp;
        System.out.println(a + " , " + b);
    }
}
