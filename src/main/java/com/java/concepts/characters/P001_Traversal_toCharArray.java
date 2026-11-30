package com.java.concepts.characters;

public class P001_Traversal_toCharArray {

    static void main() {

        String str = "Hello World";
        int strLength = str.length();

        System.out.println("String Length :: "+strLength);

        char[] ch = str.toCharArray();

        System.out.println("Char Arr Length :: "+ch.length);

        for (int i = 0; i <= strLength; i++) {

            System.out.println(ch[i]);

        }

    }
}
