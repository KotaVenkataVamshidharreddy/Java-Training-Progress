// Q7: Use var for local variables and observe that Java still has static types.
public class TypeInference {
    public static void main(String[] args) {
        var studentName = "Anil";
        var marks = 87;
        var percentage = 87.5;
        System.out.println(studentName + " scored " + marks + " marks (" + percentage + "%)");
    }
}
