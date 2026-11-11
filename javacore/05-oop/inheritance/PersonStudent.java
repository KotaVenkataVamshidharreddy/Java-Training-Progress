// Demonstrates inheritance with a Person Student example.
public class PersonStudent {
    static class Person {
        String name;
        Person(String name) {
            this.name = name;
        }
    }
    static class Student extends Person {
        Student(String name) {
            super(name);
        }
        void introduce() {
            System.out.println("Student: " + name);
        }
    }
    public static void main(String[] args) {
        new Student("Mina").introduce();
    }
}
