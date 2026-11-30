package com.java.concepts.characters;

public class N007_CountCharacters {

    /* *
       Count and Categorize Uppercase, Lowercase, Digits, and Special Characters
    * */
    static void main() {

        String input = "Hi Auto_2026!#";
        int uc = 0;
        int lc = 0;
        int ds = 0;
        int sc = 0;

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                uc++;
            } else if (c >= 'a' && c <= 'z') {
                lc++;
            } else if (c >= '0' && c <= '9') {
                ds++;
            } else {
                sc++;
            }
        }
        System.out.println(uc);
        System.out.println(lc);
        System.out.println(ds);
        System.out.println(sc);

    }

}
