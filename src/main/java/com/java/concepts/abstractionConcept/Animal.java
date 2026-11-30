package com.java.concepts.abstractionConcept;

abstract class Animal {

    abstract void sound();

    abstract void sniff();

    void eat() {
        System.out.println("Animal Eating");
    }

    void tail() {
        System.out.println("Animal Tail");
    }

}
