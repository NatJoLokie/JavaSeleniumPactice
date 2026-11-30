package com.java.concepts.characters;

public class P004_PrintOnlyLowerCaseChars {

    static void main() {

        String str = "Hello World";

        char[] ch = str.toCharArray();
        int chLen = ch.length;

        for (int i = 0; i < chLen; i++) {
            if (ch[i] >= 'a' && ch[i] <= 'z')
                System.out.println(ch[i]);
        }

    }

}

