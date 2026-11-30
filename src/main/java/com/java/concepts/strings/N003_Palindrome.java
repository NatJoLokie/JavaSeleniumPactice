package com.java.concepts.strings;

public class N003_Palindrome {

    static void main() {

        String str = "madam";
        int strLen = str.length();
        int l = 0;
        int r = strLen - 1;
        System.out.println(strLen);
        System.out.println(l + " " + r);
        boolean isPalindrome = true;

        while (l < r) {
            if (str.charAt(l) != str.charAt(r)) {
                isPalindrome = false;
                break;
            }
            r--;
            l++;
        }
        if (isPalindrome) {
            System.out.println("The input String " + str + " is a Palindrome");
        } else {
            System.out.println("The input String " + str + " is not a Palindrome");
        }


    }
}
