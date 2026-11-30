package com.java.concepts.arrays.revision;

public class R002_PrimeNumberCheck {


    static void main() {
        int n = 7;
        boolean pF = false;
        int nZ = 0;
        if (n > 1) {
            for (int i = 2; i < n; i++) {
//                System.out.println(n + " " + i + " = " + (n % i));
                if (n % i == 0) {
                    nZ = nZ + 1;
                }
            }
        }

        System.out.println(nZ);
        if (n > 1 && nZ < 1) {
            System.out.println(n + " is Prime");
        } else {
            System.out.println(n + " is Not Prime");
        }


    }
}
