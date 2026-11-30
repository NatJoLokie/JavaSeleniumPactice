package com.java.concepts.strings;

import org.openqa.selenium.devtools.v85.dom.model.ShapeOutsideInfo;

public class N001_ReverseStringSwap {
    static void main() {
        String inpStr = "madam is an automation Engineer";

        for (String s : inpStr.split(" ")) {
            if (s.startsWith("au") && s.endsWith("n")) {
                System.out.println(s);
            }
        }
        System.out.println("---");

        char[] ch = inpStr.toCharArray();

        int chLen = ch.length - 1;

        int l = 0;
        int r = chLen;

        while (l < r) {
            char temp = ch[l];
            ch[l] = ch[r];
            ch[r] = temp;

            l++;
            r--;
        }

        String s = String.valueOf(ch);
        System.out.println(s.equals(inpStr));


    }
}
