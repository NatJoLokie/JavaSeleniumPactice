package com.java.concepts.characters;

public class N008_ToCamelCase {
    /* *
     * Convert the given input to CamelCase
     * without using inbuilt methods
     * */
    static void main() {

        String inputStr = "hi welcome to india";
        String[] splitStr = inputStr.split(" ");
        StringBuilder sb = new StringBuilder();
        String strApp = null;
        int cap = 0;
        for (String sS : splitStr) {
//            System.out.println(sS);
            char[] ca = sS.toCharArray();
            for (int i = 0; i < sS.length(); i++) {
                if (i == 0) {
                    if (ca[i] >= 'a' && ca[i] <= 'z') {
                        ca[i] = (char) (ca[i] - 32);
                    }
                }
                sb.append(ca[i]);
            }
            sb.append(" ");
        }
        String sbString = sb.toString();
        System.out.println(sbString);

    }
}
