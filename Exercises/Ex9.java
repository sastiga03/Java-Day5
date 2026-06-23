package Exercises;
import java.util.TreeSet;
public class Ex9 {

	public static void main(String[] args) {
		
		        TreeSet<Integer> marks = new TreeSet<>();
		        marks.add(85);
		        marks.add(92);
		        marks.add(78);
		        marks.add(67);
		        marks.add(95);
		        marks.add(88);
		        marks.add(73);
		        marks.add(92); 

		        
		        System.out.println("Marks: " + marks);

		        System.out.println("Marks ): " + marks.descendingSet());
		        System.out.println("First Mark: " + marks.first());
		        System.out.println("Last Mark: " + marks.last());

		        System.out.println("Does 88 exist? " + marks.contains(88));
		        System.out.println("Marks less than 85: " + marks.headSet(85));

		        System.out.println("Marks above 85: " + marks.tailSet(85));
		        marks.remove(73);
		        System.out.println("After removing 73: " + marks);
		        System.out.println(" Marks Count: " + marks.size());

	}

}
