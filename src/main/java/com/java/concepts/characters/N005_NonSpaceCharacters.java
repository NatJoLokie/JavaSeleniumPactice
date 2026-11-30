package com.java.concepts.characters;

public class N005_NonSpaceCharacters {

    static void main() {
        String intupString = "This is the big show";
        int count = 0;
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < intupString.length(); i++) {
            if (intupString.charAt(i) != ' ') {
                count++;
                sb.append(intupString.charAt(i));
            }
        }
        System.out.println(sb);
        System.out.println(count);
    }
}
