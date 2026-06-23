package Exercises;
import java.util.*;

public class Ex5 {

	public static void main(String[] args) {
		 Vector<String> transaction = new Vector<>();
		    transaction.add("1001");
	        transaction.add("1002");
	        transaction.add("1003");
	        transaction.add("1004");
	        transaction.add("1004");
	        System.out.println("Vector : "+ transaction);
	        System.out.println("Size of the Transaction:" + transaction.size());
	        System.out.println("checking whether 1002 exists :" + transaction.contains("1003"));
	        
	}

}
