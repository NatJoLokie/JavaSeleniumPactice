package com.java.concepts.characters;

public class N006_ToggleCharacters {
    /* ** Program should check if the character is capital or small and toggle the chars
       if Value Caps toggle it to small
       if Value Small toggle it to Caps
       if Value Special toggle it to Ascii
       if Value Number toggle it to corresponding Ascii

       Do not use inbuilt functions
       OutPut as a String
       ** */
    static void main() {

        String inputText = "H3l!0 W@+1d";
        char[] charArr = inputText.toCharArray();
        StringBuilder sb = new StringBuilder();

        System.out.println(inputText);

        System.out.println((char) ('H' + 32));

        for (int i = 0; i < inputText.length(); i++) {
            if (charArr[i] >= 'A' && charArr[i] <= 'Z') {
                sb.append((char) (charArr[i] + 32));
            } else if (charArr[i] >= 'a' && charArr[i] <= 'z') {
                sb.append((char) (charArr[i] - 32));
            } else if (charArr[i] >= '0' && charArr[i] <= '9') {
                sb.append(charArr[i]);
            } else if (!(charArr[i] >= 'A' && charArr[i] <= 'Z' ||
                    charArr[i] >= 'a' && charArr[i] <= 'z' ||
                    charArr[i] >= '0' && charArr[i] <= '9')) {
                sb.append((int) charArr[i]);
            }


        }
        String outputString = sb.toString();
        System.out.println(outputString);
    }
}
