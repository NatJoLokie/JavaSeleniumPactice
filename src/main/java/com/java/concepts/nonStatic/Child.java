package com.java.concepts.nonStatic;

public class Child extends Parent {

    @Override
    void display() {
        System.out.println("Child");
    }

    void login() {
        System.out.println("Child Login");
    }
}
