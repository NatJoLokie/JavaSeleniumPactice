package com.java.concepts.strings;

public class N003_PalindromeLeetCode {

    static void main() {

        String str = "A man, a plan, a canal: Panama";
        String aCase = str.toLowerCase();
        String replaced = aCase.replaceAll("[^a-zA-Z0-9]", "");


        char[] ch = replaced.toCharArray();

        int l = 0;
        int r = ch.length - 1;
        boolean isPalindrome = true;
        while (l < r) {
            if (ch[l] != ch[r]) {
                isPalindrome = false;
                break;
            }
            l++;
            r--;
        }

        if(isPalindrome){
            System.out.println("Is Palindrome");
        }else {
            System.out.println("Is Not APalindrome");

        }


    }
}
