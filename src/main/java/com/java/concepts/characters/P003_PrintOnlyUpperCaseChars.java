package com.java.concepts.characters;

public class P003_PrintOnlyUpperCaseChars {

    static void main() {

        String str = "Hello World";

        char[] ch = str.toCharArray();

        int chLen = ch.length;


        for (int i = 0; i < chLen; i++) {
            if (ch[i] >= 'A' && ch[i] <= 'Z')
                System.out.println(ch[i]);
        }

    }

}

