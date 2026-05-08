import java.util.InputMismatchException;
import java.util.Scanner;


public class RobustCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double num1, num2, result;
        int choice;
        boolean keepRunning = true;

        System.out.println("=== Welcome to the Robust Java Calculator ===");

        do {
            try {
                
                System.out.println("\nSelect an Operation:");
                System.out.println("1. Addition (+)");
                System.out.println("2. Subtraction (-)");
                System.out.println("3. Multiplication (*)");
                System.out.println("4. Division (/)");
                System.out.println("5. Exit");
                System.out.print("Enter your choice (1-5): ");

                choice = scanner.nextInt();

                
                if (choice == 5) {
                    keepRunning = false;
                    System.out.println("Exiting the calculator. Goodbye!");
                    break;
                }

            
                if (choice < 1 || choice > 5) {
                    System.out.println("Error: Invalid choice! Please select between 1 and 5.");
                    continue;
                }

               
                System.out.print("Enter first number: ");
                num1 = scanner.nextDouble();
                System.out.print("Enter second number: ");
                num2 = scanner.nextDouble();

            
                switch (choice) {
                    case 1: 
                        result = num1 + num2;
                        System.out.printf("Result: %.2f + %.2f = %.2f\n", num1, num2, result);
                        break;

                    case 2: 
                        result = num1 - num2;
                        System.out.printf("Result: %.2f - %.2f = %.2f\n", num1, num2, result);
                        break;

                    case 3:
                        result = num1 * num2;
                        System.out.printf("Result: %.2f * %.2f = %.2f\n", num1, num2, result);
                        break;

                    case 4: 
                        if (num2 == 0) {
                            System.out.println("Error: Cannot divide by zero (Undefined).");
                        } else {
                            result = num1 / num2;
                            System.out.printf("Result: %.2f / %.2f = %.2f\n", num1, num2, result);
                        }
                        break;

                    default:
                        System.out.println("Unexpected error occurred.");
                        break;
                }

            } catch (InputMismatchException e) {
                
                System.out.println("Error: Invalid Input! Please enter numeric values only.");
                scanner.nextLine(); 
            } catch (Exception e) {
                
                System.out.println("An unexpected error occurred: " + e.getMessage());
                scanner.nextLine(); 
            }

        } while (keepRunning);

        scanner.close();
        System.out.println("Calculator Process Terminated.");
    }
}