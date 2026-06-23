package Exercises;
import java.util.*;
public class Ex6 {
	public static void main(String[] args) {
		HashSet<Integer> hs=new HashSet<>();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter n:");
		int n =sc.nextInt();
		System.out.println("ENTER THE NUMBERS:");
		for(int i=0;i<n;i++) {
			int id=sc.nextInt();
			hs.add(id);
		}
		System.out.println("final op:"+ hs);
	}
	
	
}
