package com.java.concepts.thisKeyword;

public class ThisMainMethod {

    static void main(String[] args) {

        ThisMethod tm = new ThisMethod();
        ThisMethod tm1 = new ThisMethod(99);
        ThisMethod tm2 = new ThisMethod("Jesus");

        tm.printName("Alpha");

        System.out.println(tm2.name);

        tm1.disName();

        int a = 10;
        int b = 10;

        double ans = a + b;
        System.out.println("Answer : " + ans);


    }

}
