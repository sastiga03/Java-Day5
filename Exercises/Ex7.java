package Exercises;
import java.util.*;
public class Ex7 {

	public static void main(String[] args) {
		LinkedHashSet<Integer> lhs=new LinkedHashSet<>();
		lhs.add(10001);
		lhs.add(10002);
		lhs.add(10003);
		lhs.add(10004);
		lhs.add(10004);
		lhs.add(10001);
		System.out.println("The final linked hash set :"+ lhs);
	}

}
