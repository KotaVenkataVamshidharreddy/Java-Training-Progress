public final class ImmutableStudent {
    private final String name;
    private final int rollNumber;

    public ImmutableStudent(String name, int rollNumber) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name is required.");
        }
        this.name = name;
        this.rollNumber = rollNumber;
    }

    public String getName() {
        return name;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public static void main(String[] args) {
        ImmutableStudent student = new ImmutableStudent("Maya", 15);
        System.out.println(student.getName() + " #" + student.getRollNumber());
    }
}
