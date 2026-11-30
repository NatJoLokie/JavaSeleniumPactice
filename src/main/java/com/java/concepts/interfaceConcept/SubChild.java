package com.java.concepts.interfaceConcept;

public class SubChild extends Child {
    @Override
    public void load() {
        System.out.println("Sub Child Load");

    }

    @Override
    public void reload() {
        System.out.println("Sub Child Reload");
    }
}
