package com.java.concepts.interface_multi_Inheritance;

public interface Parent2 {
    default void test() {
        System.out.println("Parent2 Test 2");

    }


    void login();
}
