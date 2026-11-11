// Q2: Determine whether a year is a leap year.
public class LeapYear {
    public static void main(String[] args) {
        int year = 2024;
        boolean leap = year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
        System.out.println(year + (leap ? " is" : " is not") + " a leap year");
    }
}
