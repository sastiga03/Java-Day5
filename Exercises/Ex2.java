package Exercises;

import java.util.ArrayList;

public class Ex2 {

    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();
        names.add("Sastiga");
        names.add("Harshini");
        names.add("Divya");
        names.add("Sreemathi");
        names.add("Swarna");
        System.out.println("After adding employees: " + names);
        names.add(5, "Kavin"); 
        System.out.println("After inserting Kavin: " + names);
        names.remove("Divya");
        System.out.println("After removing Divya: " + names);
        System.out.println("Sastiga exists? " + names.contains("Sastiga"));
        System.out.println("Index of Harshini: " + names.indexOf("Harshini"));
        names.set(1, "Ananya");
        System.out.println("After replacement: " + names);
        System.out.println("Name at index 3: " + names.get(3));
        System.out.println("Is list empty? " + names.isEmpty());
        System.out.println("Total employees: " + names.size());
        names.clear();
        System.out.println("After clearing: " + names);
        System.out.println(" Is list empty now? " +  names.isEmpty());
    }
}