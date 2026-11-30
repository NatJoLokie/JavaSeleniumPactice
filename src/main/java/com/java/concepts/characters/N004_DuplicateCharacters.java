package com.java.concepts.characters;

public class N004_DuplicateCharacters {

    static void main() {

        System.out.println((int) 'a');
        System.out.println((int) 'z');
        System.out.println((int) 'A');
        System.out.println((int) 'Z');
        System.out.println((int) '0');
        System.out.println((int) '9');

        String str = "hack";

        char[] charA = str.toCharArray();

        int length = charA.length;

        for (int i = 0; i < length; i++) {

            System.out.println(charA[i]);

        }


    }
}
