import java.util.*;

public class GreatLessRearrangement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array (between 3 and 9): ");
        int N = sc.nextInt();
        while (N < 3 || N > 9) {
            System.out.println("Invalid input. Please enter a size between 3 and 9: ");
            N = sc.nextInt();
        }

        int A[] = new int[N];
        System.out.println("Enter " + N + " positive integers: ");
        for (int i = 0; i < N; i++) {
            A[i] = sc.nextInt();
            while (A[i] <= 0) {
                System.out.println("Invalid input. Please enter a positive integer: ");
                A[i] = sc.nextInt();
            }
        }

        System.out.println("Original array: ");
        for (int i = 0; i < N; i++)
            System.out.print(A[i] + " ");

        System.out.println("\nRearranged array: ");
        for (int i = 0; i < N - 1; i++) {
            if (i % 2 == 0) {
                if (A[i] > A[i + 1]) {
                    int swap = A[i];
                    A[i] = A[i + 1];
                    A[i + 1] = swap;
                }
            }
            else {
                if (A[i] < A[i + 1]) {
                    int swap = A[i];
                    A[i] = A[i + 1];
                    A[i + 1] = swap;
                }
            }
        }
    
        for (int i = 0; i < N; i++)
            System.out.print(A[i] + " ");
    
}
}
/**
import java.util.*;

public class GreatLessRearrangement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array (between 3 and 9): ");
        int N = sc.nextInt();
        while (N < 3 || N > 9) {
            System.out.println("Invalid input. Please enter a size between 3 and 9: ");
            N = sc.nextInt();
        }

        int A[] = new int[N];
        System.out.println("Enter " + N + " positive integers: ");
        for (int i = 0; i < N; i++) {
            A[i] = sc.nextInt();
            while (A[i] <= 0) {
                System.out.println("Invalid input. Please enter a positive integer: ");
                A[i] = sc.nextInt();
            }
        }

        System.out.println("Original array: ");
        for (int i = 0; i < N; i++)
            System.out.print(A[i] + " ");

        boolean swapped;
        do {
            swapped = false;
            for (int i = 0; i < N - 1; i++) {
                if (i % 2 == 0) {
                    if (A[i] > A[i + 1]) {
                        int swap = A[i];
                        A[i] = A[i + 1];
                        A[i + 1] = swap;
                        swapped = true;
                    }
                } else {
                    if (A[i] < A[i + 1]) {
                        int swap = A[i];
                        A[i] = A[i + 1];
                        A[i + 1] = swap;
                        swapped = true;
                    }
                }
            }
        } while (swapped);

        System.out.println("\nRearranged array: ");
        for (int i = 0; i < N; i++)
            System.out.print(A[i] + " ");
    }
}*/