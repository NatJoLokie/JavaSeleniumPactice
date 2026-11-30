package com.java.concepts.numberSystem;

import java.util.ArrayList;
import java.util.List;

public class NS004_ExtractDigitsInIntegerStoreInListReverse {
    /*
       Extract the numbers from Right to Left and store them in an array
       Example: [7,6,5,4,3,2,1]
     */
    static void main() {

        int n = 12301;
        int temp = n;
        int divisor = 1;
        System.out.println(n);
        // Finding the placement of the divisor
        while (temp > 10) {
            divisor = divisor * 10;
            temp = temp / 10;
        }
        System.out.println(temp);
        System.out.println(divisor);
//        System.out.println(n / divisor);
//        System.out.println(n % divisor);
        System.out.println("----");
        List<Integer> output = new ArrayList<>();
        int d = 0;
        while (divisor > 0) {
            d = n / divisor;
            System.out.println(d);
            output.add(d);
            n = n % divisor;
//            System.out.println(n);
            divisor = divisor / 10;
//            System.out.println(divisor);
        }
        System.out.println(output.toString());

    }
}
