// Q4: Practise Fix Null Check.
public class FixNullCheck {
    public static void main(String[] args) {
        String value = null;
        if (value!=null&&!value.isEmpty())System.out.println(value);
        else System.out.println("No value");
    }
}
