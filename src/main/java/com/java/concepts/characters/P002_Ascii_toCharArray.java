package com.java.concepts.characters;

public class P002_Ascii_toCharArray {

    static void main() {

        String inputStr = "Hello World";

        char[] charStr = inputStr.toCharArray();

        int chLength = charStr.length;

        System.out.println((int)'a');
        System.out.println((char)(97+25));
        System.out.println((int)'A');
        System.out.println((char)(65+25));

        for (int i = 0; i < chLength; i++) {
            System.out.println(charStr[i]+" = "+(int)charStr[i]);
        }
    }
}
