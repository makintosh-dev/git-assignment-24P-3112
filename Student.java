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

    public char grade() {
        if (average() >= 85) {
            return 'A';
        } else if (average() >= 80) {
            return 'B';
        } else if (average() >= 70) {
            return 'C';
        } else if (average() >= 60) {
            return 'D';
        } else {
            return 'F';
        }
    }
}
