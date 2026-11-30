package com.java.concepts.abstractionConcept;

public class Puppy extends Dog {
    void sound() {

        System.out.println("Puppy Sounding");

    }

    @Override
    void sniff() {

        System.out.println("Puppy Sniff");

    }
}
