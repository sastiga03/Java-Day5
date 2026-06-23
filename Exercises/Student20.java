package Exercises;
import java.util.*;
public class Student20 {

	public static void main(String[] args) {
		TreeSet<Student> students = new TreeSet<>();
        students.add(new Student(103, "Ravi", 78));
        students.add(new Student(101, "Arul", 85));
        students.add(new Student(105, "Kumar", 88));
        students.add(new Student(102, "Priya", 90));
        students.add(new Student(104, "Divya", 82));
        for(Student s : students) {
            System.out.println(s);
        }

	}

}
