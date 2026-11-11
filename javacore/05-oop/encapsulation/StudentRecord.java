// Q2: Keep fields private and validate a student's score through a setter.
public class StudentRecord {
    private String name;
    private int score;
    public void setName(String name) {
        if (name != null && !name.isBlank()) this.name = name;
    }
    public void setScore(int score) {
        if (score >= 0 && score <= 100) this.score = score;
    }
    public String summary() {
        return name + " scored " + score;
    }
    public static void main(String[] args) {
        StudentRecord student = new StudentRecord();
        student.setName("Neha");
        student.setScore(92);
        System.out.println(student.summary());
    }
}
