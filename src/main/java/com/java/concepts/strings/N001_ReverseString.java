package com.java.concepts.strings;

public class N001_ReverseString {
    static void main() {
        String inpStr = "Tech No Tip";

        char[] ch = inpStr.toCharArray();

        int chLen = ch.length;

        StringBuilder sb = new StringBuilder();

        for (int i = chLen - 1; i >= 0; i--) {
            System.out.print(ch[i]);
            sb.append(ch[i]);
        }
        String revStr = sb.toString();
//        System.out.println(revStr);
    }
}
