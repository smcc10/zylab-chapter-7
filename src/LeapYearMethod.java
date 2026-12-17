import java.util.Scanner;

public class LeapYearMethod {
    private int year;
    public LeapYearMethod(int yearInput) {
        year = yearInput;
    }

    public boolean isLeapYear() {
        if (year % 400 == 0) {
            return true;
        }
        else if (year % 100 == 0) {
            return false;
        }
        else if (year % 4 == 0) {
            return true;
        }
        else {
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        int yearInput = scnr.nextInt();

        LeapYearMethod leap = new LeapYearMethod(yearInput);

        if (leap.isLeapYear()) {
            System.out.println(yearInput + " is a leap year.");
        }
        else {
            System.out.println(yearInput + " is not a leap year.");
        }
    }
}
