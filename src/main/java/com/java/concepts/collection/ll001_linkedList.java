package com.java.concepts.collection;

import java.util.Iterator;
import java.util.LinkedList;

public class ll001_linkedList {
    static void main(String[] args) {

        LinkedList ll = new LinkedList<>();

        ll.add("List1");
        ll.add("list2");
        ll.add("list3");
        ll.add("list4");
        ll.add("list5");
        ll.add("list6");
        ll.add("list7");
        ll.add("list8");

        Iterator it = ll.iterator();

        while (it.hasNext()) {
            System.out.println(it.next());
        }
        System.out.println("--------");
        System.out.println(ll);

        LinkedList<Character> llc = new LinkedList<>();
        LinkedList<String> lls = new LinkedList<>();
        LinkedList<Integer> lli = new LinkedList<>();
        LinkedList<Float> llf = new LinkedList<>();
        LinkedList<Double> lld = new LinkedList<>();


    }
}
