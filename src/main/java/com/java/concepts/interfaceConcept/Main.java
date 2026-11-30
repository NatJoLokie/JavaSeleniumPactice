package com.java.concepts.interfaceConcept;

public class Main {

    static void main(String[] args) {

//        Parent parent = new Parent();

        Child child = new Child();

        child.load();
        child.reload();

        SubChild subChild = new SubChild();

        subChild.load();
        subChild.reload();

        subChild.back();
        Parent.refresh();


    }
}
