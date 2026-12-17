import java.util.Scanner;

public class DigitFrequencySort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int num = sc.nextInt();

        while (num <= 0) {
            System.out.print("Invalid input. Enter a positive integer: ");
            num = sc.nextInt();
        }

        int[] freq = new int[10];
        int temp = num;
        while (temp > 0) {
            freq[temp % 10]++;
            temp /= 10;
        }

        System.out.print("Descending order: ");
        for (int d = 9; d >= 0; d--) {
            for (int c = 0; c < freq[d]; c++) {
                System.out.print(d);
            }
        }

        System.out.print("\nAscending order: ");
        int firstNonZero = -1;
        for (int d = 1; d <= 9; d++) {
            if (freq[d] > 0) {
                firstNonZero = d;
                System.out.print(d);
                freq[d]--;
                break;
            }
        }

        for (int d = 0; d <= 9; d++) {
            for (int c = 0; c < freq[d]; c++) {
                System.out.print(d);
            }
        }
        System.out.println();
    }
}
