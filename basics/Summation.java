import java.util.Scanner;

public class Summation {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt(); // e.g., 5
        int arr[] = new int[size];
        int i;

        // Input loop
        for (i = 0; i <= size - 1; i++) {
            arr[i] = scanner.nextInt();
        }

        // Summation loop
        int sum = 0;
        for (i = 0; i <= size - 1; i++) {
            sum = sum + arr[i];
        }

        System.out.println(sum);
        scanner.close();
    }
}