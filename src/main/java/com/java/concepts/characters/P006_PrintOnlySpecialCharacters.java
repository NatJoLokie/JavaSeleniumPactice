package com.java.concepts.characters;

public class P006_PrintOnlySpecialCharacters {

    static void main() {

        String str = "H3l!0 W@+1d";
        String newString = null;
        StringBuilder sb = new StringBuilder();

        char[] ch = str.toCharArray();
        int chLen = ch.length;
/*
        for (int i = 0; i < chLen; i++) {
            if (!(ch[i] >= 'a' && ch[i] <= 'z' ||
                    ch[i] >= 'A' && ch[i] <= 'Z' ||
                            ch[i] <= ' ' ||
                            ch[i] >= '0' && ch[i]<='9'))
                System.out.println(ch[i]);
        }*/

        for (int i = 0; i < chLen; i++) {
            if ((ch[i] >= 'a' && ch[i] <= 'z' ||
                    ch[i] >= 'A' && ch[i] <= 'Z' ||
                    ch[i] >= '0' && ch[i] <= '9')) {

//                System.out.println(ch[i]);
                StringBuilder append = sb.append(ch[i]);
                newString = append.toString();
            }
        }
        System.out.println(newString);
    }

}

