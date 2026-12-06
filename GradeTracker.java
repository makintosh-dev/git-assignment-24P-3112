public class GradeTracker {

    public static void main(String[] args) {

        Student student1 = new Student("Ali", "01", 85);
        Student student2 = new Student("Ahmed", "02", 90);
        Student student3 = new Student("Sara", "03", 78);

        System.out.println("Student Grade Tracker");
        System.out.println("---------------------");

        System.out.println(student1.name + " (" + student1.rollNumber + ") Average: " + student1.average());

        System.out.println(student2.name + " (" + student2.rollNumber + ") Average: " + student2.average());

        System.out.println(student3.name + " (" + student3.rollNumber + ") Average: " + student3.average());
    }
}