// Demonstrates access modifiers with a Protected Access example.
public class ProtectedAccess {
    protected String department = "Engineering";
    static class TeamMember extends ProtectedAccess {
        void printDepartment() {
            System.out.println(department);
        }
    }
    public static void main(String[] args) {
        new TeamMember().printDepartment();
    }
}
