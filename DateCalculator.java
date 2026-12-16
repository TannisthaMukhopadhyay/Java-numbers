import java.util.Scanner;

public class DateCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter day number (1-366): ");
        int dayNumber = scanner.nextInt();

        System.out.print("Enter year (yyyy): ");
        int year = scanner.nextInt();

        System.out.print("Enter N (1-100): ");
        int n = scanner.nextInt();

        scanner.close();

        if (dayNumber < 1 || dayNumber > 366) {
            System.out.println("Error: Day number must be between 1 and 366.");
            return;
        }

        if (n < 1 || n > 100) {
            System.out.println("Error: N must be between 1 and 100.");
            return;
        }

        int month = 1;
        int day = dayNumber;

        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            if (day > 31 + 29) {
                day -= 31 + 29;
                month = 3;
            } else if (day > 31) {
                day -= 31;
                month = 2;
            }
        } else {
            if (day > 31 + 28) {
                day -= 31 + 28;
                month = 3;
            } else if (day > 31) {
                day -= 31;
                month = 2;
            }
        }

        if (month == 1) {
            System.out.println("ENTERED DATE: JANUARY " + day + ", " + year);
        } else if (month == 2) {
            if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                System.out.println("ENTERED DATE: FEBRUARY " + day + ", " + year);
            } else {
                System.out.println("ENTERED DATE: FEBRUARY " + day + ", " + year);
            }
        } else if (month == 3) {
            System.out.println("ENTERED DATE: MARCH " + day + ", " + year);
        }

        int futureDay = dayNumber + n;
        int futureMonth = month;
        int futureYear = year;

        while (futureDay > 365) {
            futureDay -= 365;
            futureYear++;
        }

        if ((futureYear % 4 == 0 && futureYear % 100 != 0) || (futureYear % 400 == 0)) {
            if (futureDay > 31 + 29) {
                futureDay -= 31 + 29;
                futureMonth = 3;
            } else if (futureDay > 31) {
                futureDay -= 31;
                futureMonth = 2;
            }
        } else {
            if (futureDay > 31 + 28) {
                futureDay -= 31 + 28;
                futureMonth = 3;
            } else if (futureDay > 31) {
                futureDay -= 31;
                futureMonth = 2;
            }
        }

        if (futureMonth == 1) {
            System.out.println(n + " DAYS LATER: JANUARY " + futureDay + ", " + futureYear);
        } else if (futureMonth == 2) {
            if ((futureYear % 4 == 0 && futureYear % 100 != 0) || (futureYear % 400 == 0)) {
                System.out.println(n + " DAYS LATER: FEBRUARY " + futureDay + ", " + futureYear);
            } else {
                System.out.println(n + " DAYS LATER: FEBRUARY " + futureDay + ", " + futureYear);
            }
        } else if (futureMonth == 3) {
            System.out.println(n + " DAYS LATER: MARCH " + futureDay + ", " + futureYear);
        }
    }
}

