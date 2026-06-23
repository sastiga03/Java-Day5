package Exercises;

class Student implements Comparable<Student> {
    int rollNo;
    String name;
    int mark;

    Student(int rollNo, String name, int mark) {
        this.rollNo = rollNo;
        this.name = name;
        this.mark = mark;
    }

    public int compareTo(Student s) {
        return this.rollNo - s.rollNo; 
    }

    public String toString() {
        return "Roll No: " + rollNo +
               ", Name: " + name +
               ", Mark: " + mark;
    }
}