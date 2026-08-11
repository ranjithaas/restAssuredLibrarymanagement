package org.example;

import java.util.HashSet;
import java.util.Set;

public class Javaconcepts {

    public static void main(String args[]) {
        Set<Integer> hashSet = new HashSet<Integer>();

        for (int i = 0; i < 10000; i++) {
            hashSet.add(i);


        }

        System.out.println(hashSet);
    }
}
