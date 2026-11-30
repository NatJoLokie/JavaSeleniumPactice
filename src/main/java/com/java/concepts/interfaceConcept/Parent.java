package com.java.concepts.interfaceConcept;

public interface Parent {
    abstract void load();

    public void reload();

    static void refresh() {
        System.out.println("Parent Refresh");
    }

    default void back() {
        System.out.println("Parent Back");
    }


}
