// Q1: Create a Student object and print its details.
public class Student {
    String name;
    int rollNumber;
    void printDetails() {
        System.out.println(name + " (#" + rollNumber + ")");
    }
    public static void main(String[] args) {
        Student student = new Student();
        student.name = "Ravi";
        student.rollNumber = 21;
        student.printDetails();
    }
}
