// Q1: Repeat a menu at least once and stop when choice 0 is selected.
public class MenuLoop {
    public static void main(String[] args) {
        int[] choices = {1, 2, 0}; int index = 0, choice;
        do {
            choice = choices[index++];
            System.out.println("Selected " + choice);
        } while (choice != 0 && index < choices.length);
    }
}
