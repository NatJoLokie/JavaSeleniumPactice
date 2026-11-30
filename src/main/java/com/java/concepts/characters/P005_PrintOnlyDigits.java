package com.java.concepts.characters;

public class P005_PrintOnlyDigits {

    static void main() {

        String str = "H3ll0 W0r1d";

        StringBuilder sb = new StringBuilder();

        char[] ch = str.toCharArray();
        int chLen = ch.length;

        for (int i = 0; i < chLen; i++) {
            if (!(ch[i] >= 'a' && ch[i] <= 'z' ||
                    ch[i] >= 'A' && ch[i] <= 'Z' ||
                    ch[i] <= ' ')) {
                System.out.println(ch[i]);
                sb.append(ch[i]);
            }
        }
        System.out.println("---");
        System.out.println((sb.toString()).equals("3001"));
        System.out.println(sb.getClass());

    }

}