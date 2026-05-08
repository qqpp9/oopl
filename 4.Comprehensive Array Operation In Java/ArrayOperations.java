import java.util.Scanner;

public class ArrayOperations {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Comprehensive Array Operations ===");
        
        // Step 1: Initialize the array
        System.out.print("Enter the number of elements (N): ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            System.out.print("Element [" + i + "]: ");
            arr[i] = sc.nextInt();
        }

        int choice;
        do {
            System.out.println("\n--- Array Operations Menu ---");
            System.out.println("1. Display Array Elements");
            System.out.println("2. Find Maximum and Minimum");
            System.out.println("3. Calculate Sum and Average");
            System.out.println("4. Search for an Element (Linear Search)");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Array Elements: ");
                    for (int x : arr) {
                        System.out.print(x + " ");
                    }
                    System.out.println();
                    break;

                case 2: 
                    int min = arr[0];
                    int max = arr[0];
                    for (int i = 1; i < n; i++) {
                        if (arr[i] < min) min = arr[i];
                        if (arr[i] > max) max = arr[i];
                    }
                    System.out.println("Minimum Element: " + min);
                    System.out.println("Maximum Element: " + max);
                    break;

                case 3: 
                    int sum = 0;
                    for (int x : arr) {
                        sum += x;
                    }
                    double avg = (double) sum / n;
                    System.out.println("Sum of Elements: " + sum);
                    System.out.println("Average of Elements: " + avg);
                    break;

                case 4: 
                    System.out.print("Enter the element to search for: ");
                    int key = sc.nextInt();
                    boolean found = false;
                    for (int i = 0; i < n; i++) {
                        if (arr[i] == key) {
                            System.out.println("Element " + key + " found at index: " + i);
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Element " + key + " not found in the array.");
                    }
                    break;

                case 5:
                    System.out.println("Exiting Array Operations program.");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 5);

        sc.close();
    }
}