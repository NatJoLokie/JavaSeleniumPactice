package com.java.concepts.strings;

public class N006_SwapTwoStringsSubStrings {

    static void main() {
        String a = "Hello";
        String b = "Worldso";
        int aL = a.length();
        System.out.println(aL);
        a = a + b;
        System.out.println("a+b = " + a);
        b = a.substring(0, aL);
        System.out.println("b = " + b);
        a = a.substring(aL);

        System.out.println("a = " + a);
        System.out.println("b = " + b);

    }
}
