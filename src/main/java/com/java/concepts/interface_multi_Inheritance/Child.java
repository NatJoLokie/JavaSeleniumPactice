package com.java.concepts.interface_multi_Inheritance;

public class Child implements Parent1, Parent2, ChildI {
    @Override
    public void test() {
        System.out.println("Child Test");

    }

    @Override
    public void login() {
    }


}
