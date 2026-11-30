package com.java.concepts.strings;

public class N003_PalindromeLeetCodeEn {

    static void main() {

        String str = "A man, a plan, a canal: Panama";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            if (Character.isLetterOrDigit(str.charAt(i))) {
//                System.out.println(str.charAt(i));
                sb.append(Character.toLowerCase(str.charAt(i)));
            }
        }
        String sbString = sb.toString();

        System.out.println(sbString);

        int l = 0;
        int r = sb.length() - 1;

        boolean isPalindrome = true;

        while (l < r) {
            if (sbString.charAt(l) != sbString.charAt(r)) {
                isPalindrome = false;
                break;
            }
            l++;
            r--;
        }
        if (isPalindrome) {
            System.out.println("Is Palindrome");
        } else {
            System.out.println("Is Not A Palindrome");
        }


    }
}
