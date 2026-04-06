import java.util.Scanner;

public class LeapYear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a year: ");
        int year = sc.nextInt();

        // Check valid Gregorian year
        if (year < 1582) {
            System.out.println("The year " + year + " is not in the Gregorian calendar");
        } else {

            // ✅ Method 1: Multiple if-else
            if (year % 400 == 0) {
                System.out.println("Using if-else: Leap Year");
            } else if (year % 100 == 0) {
                System.out.println("Using if-else: Not a Leap Year");
            } else if (year % 4 == 0) {
                System.out.println("Using if-else: Leap Year");
            } else {
                System.out.println("Using if-else: Not a Leap Year");
            }

            // ✅ Method 2: Single if with logical operators
            if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                System.out.println("Using single if: Leap Year");
            } else {
                System.out.println("Using single if: Not a Leap Year");
            }
        }
    }
}