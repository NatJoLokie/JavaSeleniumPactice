package com.java.concepts.numberSystem;

import java.util.ArrayList;
import java.util.List;

public class NS001_PrintNoDigitsInIntegerLtR {

    static void main() {

        int n = 0;
        int temp = n;
        int pv = 1;

        while (temp >= 10) {
            pv = pv * 10;
            temp = temp / 10;
        }
        System.out.println(pv);

//        List<Integer> op = new ArrayList<>();
//        while (pv > 0) {
//            int d = n / pv;
//            System.out.println(d);
//            op.add(d);
//            n = n % pv;
//            pv = pv / 10;
//
//        }
//        System.out.println(op.toString());


    }
}
