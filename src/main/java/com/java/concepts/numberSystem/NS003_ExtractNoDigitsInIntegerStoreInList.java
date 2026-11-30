package com.java.concepts.numberSystem;

import java.util.ArrayList;
import java.util.List;

public class NS003_ExtractNoDigitsInIntegerStoreInList {
    /*
       Extract the numbers from Right to Left  and store them in an array
       Example: [7,6,5,4,3,2,1]
     */
    static void main() {

        int inputNo = 123456789;
        List<Integer> output = new ArrayList<Integer>();
        int ext;
        int sum = 0;

        while (inputNo > 0) {
            ext = inputNo % 10;
            output.add(ext);
            sum = sum + ext;
            System.out.println(ext);
            inputNo = inputNo / 10;
        }
        System.out.println(output.toString());
        System.out.println(output.size());
        System.out.println(sum);

    }
}
