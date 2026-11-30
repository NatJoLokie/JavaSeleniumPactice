package com.java.concepts.strings;

public class N006_SwapTwoStringsTemp {

    static void main() {
        String l = "Hello!";
        String r = "World";

        String temp = r;
        r = l;
        l = temp;


        System.out.println(l + " " + r);


    }
}
