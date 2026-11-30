package com.java.concepts.collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class col_001 {
    static void main() {

        ArrayList<Integer> al = new ArrayList<Integer>();

        al.add(10);
        al.add(5);
        al.add(15);
        al.add(25);
        al.add(35);
        al.add(55);
        al.add(75);

        Collections.shuffle(al);
        System.out.println(al);

        Collections.sort(al);

        System.out.println(al);

        System.out.println("--------");

        Iterator<Integer> it = al.iterator();

        while (it.hasNext()) {
            System.out.println(it.next());
        }


    }
}
