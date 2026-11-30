package com.java.concepts.interface_multi_Inheritance;

public class Main {
    static void main(String[] args) {
        Child c = new Child();
        c.test();
        c.test2();

        Parent1 p1 = new Child();

        p1.test();
        p1.test2();



        ChildI ci = new Child();
        ci.test2();


    }
}
