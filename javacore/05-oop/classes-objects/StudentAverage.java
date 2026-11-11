// Demonstrates classes objects with a Student Average example.
public class StudentAverage {
    private final String name;
    private final int[] marks;
    StudentAverage(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }
    double average() {
        int total = 0;
        for (int mark : marks) {
            {
                total += mark;
            }
        }
        return (double) total / marks.length;
    }
    public static void main(String[] args) {
        StudentAverage student = new StudentAverage("Ravi", new int[] {
            78, 84, 91
        }
        );
        System.out.println(student.name + ": " + student.average());
    }
}
