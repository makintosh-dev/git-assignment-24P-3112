public class Student {

    String name;
    String rollNumber;
    double marks;

    public Student(String name, String rollNumber, double marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    public double average() {
        return marks;
    }
}