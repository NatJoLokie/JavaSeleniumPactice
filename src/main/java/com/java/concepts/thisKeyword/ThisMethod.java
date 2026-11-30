package com.java.concepts.thisKeyword;

public class ThisMethod {

    String name = "initial Variable";

    ThisMethod() {
        System.out.println("Constructor calling :: ");
    }

    ThisMethod(int n) {
        System.out.println("Constructor calling :: " + n);
    }

//    ThisMethod(String s) {
//        System.out.println("Constructor calling :: " + s);
//    }

    ThisMethod(String name) {
        this.name = name;
        System.out.println("Constructor calling :: " + name);
    }


    public void printName(String name) {
        System.out.println("Before " + this.name);
        this.name = name;
        System.out.println("After " + this.name);
    }

    public void disName() {

        System.out.println("Before " + name);
    }

    static void disSName() {

        System.out.println("Static method ");
    }


}
