package Exercises;
import java.util.*;
public class Ex8 {

	public static void main(String[] args) {
		TreeSet<Integer> empIds = new TreeSet<>();

        empIds.add(105);
        empIds.add(102);
        empIds.add(109);
        empIds.add(101);
        empIds.add(103);
        empIds.add(102); 

        for (int id : empIds) {
            System.out.println(id);
	}

	}
}
