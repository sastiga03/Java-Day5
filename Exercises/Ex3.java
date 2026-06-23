package Exercises;
import java.util.*;
public class Ex3 {

	public static void main(String[] args) {
		LinkedList<String> ll=new LinkedList<>();
		ll.add("Zara");
		ll.add("Nykaa");
		ll.add("Myntra");
		ll.add("Dazeller");
		System.out.println("Names list:" + ll);
		ll.addFirst( "Lakme");
		System.out.println("Names after adding front:" + ll);
		ll.addLast("Dot and key");
		System.out.println("Names after adding at last:" + ll);
		ll.removeFirst();
		System.out.println("Names after removing first : " + ll);
		ll.removeLast();
		System.out.println("Names after removing last :" + ll);
		System.out.println("Names list:" + ll);
	}

}
