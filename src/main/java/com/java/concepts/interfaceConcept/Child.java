package com.java.concepts.interfaceConcept;

public class Child implements Parent {

//    @Override
    public void load() {
        System.out.println("Child Load");

    }

    @Override
    public void reload() {
        System.out.println("Child Reload");
    }


}
