package com.java.concepts.numberSystem;

import java.util.ArrayList;
import java.util.List;

public class NS001_PrintNoDigitsInIntegerLtRRev {

    static void main() {

        long n;
        n = 7123456701L;
        long temp = n;
        long pv = 1;
        System.out.println(n);

        while (temp > 10) {
            pv = pv * 10;
            temp = temp / 10;
        }
        System.out.println(pv);

        while (pv > 0) {
            long d = n / pv;
            System.out.println(d);
            n = n % pv;
            pv /= 10;
        }


    }
}
