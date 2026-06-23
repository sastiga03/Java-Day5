package Exercises;

import java.util.LinkedList;

public class Ex4 {

	public static void main(String[] args) {
		LinkedList<String> ll=new LinkedList<>();
		ll.add("Kavin");
		ll.add("Sastiga");
		ll.add("Harsh");
		ll.add("Prabha");
		System.out.println("Display all customers: " + ll);
		ll.addFirst("Siva");
		System.out.println("Display affter adding new cus at first: " + ll);
		ll.addLast("Saro");
		System.out.println("affter adding at last: " + ll);
		String first=ll.getFirst();
		System.out.println("get first customer: " + first);
		String last = ll.getLast();
		System.out.println("Get last customer: " + last);
		ll.removeFirst();
		System.out.println("remove first customer: " + ll);
		ll.removeLast();
		System.out.println("remove last customer: " + ll);
		Boolean con= ll.contains("Harsh");
		System.out.println("contains Harsh or not: " + con);
		int count =ll.size();
		System.out.println("Total customers: " + count );
		System.out.println("Display all customers: " + ll);

	}

}
