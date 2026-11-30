package com.java.concepts.collection;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class hm001_hashMap {

    static void main(String[] args) {

        HashMap<Integer, String> hm = new HashMap<>();

        hm.put(101, "Alice");
        hm.put(102, "Brune");
        hm.put(103, "Candice");
        hm.put(104, "Donna");
        hm.put(105, "Ethan");
        hm.put(106, "Felix");
        hm.put(107, "Gemma");

        System.out.println(hm);

        System.out.println("--------");
        for (Integer i : hm.keySet()) {
            System.out.println(i);
        }

        System.out.println("--------");
        for (String value : hm.values()) {
            System.out.println(value);
        }

        System.out.println("--------");
        for (Integer i : hm.keySet()) {
            System.out.println(i + " : " + hm.get(i));
        }


    }
}
