public class DateValidation {
    private final int day;
    private final int month;
    private final int year;

    DateValidation(int day, int month, int year) {
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Month must be from 1 to 12.");
        }
        if (day < 1 || day > daysInMonth(month, year)) {
            throw new IllegalArgumentException("Day is invalid for this month.");
        }
        this.day = day;
        this.month = month;
        this.year = year;
    }

    private static int daysInMonth(int month, int year) {
        return switch (month) {
            case 2 -> isLeapYear(year) ? 29 : 28;
            case 4, 6, 9, 11 -> 30;
            default -> 31;
        };
    }

    private static boolean isLeapYear(int year) {
        return year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
    }

    public String toString() {
        return day + "/" + month + "/" + year;
    }

    public static void main(String[] args) {
        DateValidation date = new DateValidation(29, 2, 2024);
        System.out.println(date);
    }
}
