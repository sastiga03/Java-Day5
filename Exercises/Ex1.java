package Exercises;
import java.util.*;
public class Ex1 {
	public static void main(String[] args) {
		ArrayList<String>names=new ArrayList<>();
		names.add("Sastiga");
		names.add("Harshini");
		names.add("Divya");
		names.add("Sreemathi");
		names.add("Swarna");
		System.out.println("Student names:");
		for(String n: names) {
			System.out.println(n);
		}
		names.add("Sastiga");
		names.add(null);
		System.out.println("Size of the list: " + names.size());
	}

}
