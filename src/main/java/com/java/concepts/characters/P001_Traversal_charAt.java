package com.java.concepts.characters;

public class P001_Traversal_charAt {

    static void main() {

        String str = "Hello World";
        int strLength = str.length();

        System.out.println(strLength);

        for (int i = 0; i <= strLength; i++) {

            System.out.println(str.charAt(i));

        }

    }
}
