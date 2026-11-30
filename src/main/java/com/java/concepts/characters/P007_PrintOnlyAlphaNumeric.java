package com.java.concepts.characters;

public class P007_PrintOnlyAlphaNumeric {

    static void main() {

        String str = "H3l!0 W@+1d";

        char[] ch = str.toCharArray();
        int chLen = ch.length;

        for (int i = 0; i < chLen; i++) {
            if ((ch[i] >= 'a' && ch[i] <= 'z' ||
                    ch[i] >= 'A' && ch[i] <= 'Z' ||
                    ch[i] >= '0' && ch[i] <= '9'))
                System.out.println(ch[i]);
        }

    }

}

