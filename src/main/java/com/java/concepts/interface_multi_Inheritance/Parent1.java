package com.java.concepts.interface_multi_Inheritance;

public interface Parent1 {

    default void test() {
        System.out.println("Parent1 Test 1");

    }

    default void test2() {
        System.out.println("Parent1 Test 2");

    }

    static void staticTest() {
        System.out.println("Static Test");

    }
}
