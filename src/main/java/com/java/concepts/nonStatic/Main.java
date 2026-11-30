package com.java.concepts.nonStatic;

public class Main {

    public static void main(String[] args) {

        Parent paCh = new Child();
        Parent parent = new Parent();
        Child child = new Child();

        paCh.display();
        parent.display();
        child.display();




    }
}
