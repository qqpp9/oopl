import java.util.Scanner;

class MyMath {

    public static int absolute(int n) {
        System.out.println("-> Executing: Custom int absolute()");
        return (n < 0) ? -n : n;
    }

    public static double absolute(double n) {
        System.out.println("-> Executing: Custom double absolute()");
        return (n < 0.0) ? -n : n;
    }

    public static long power(int base, int exp) {
        System.out.println("-> Executing: Custom int power()");
        long result = 1;
        for (int i = 1; i <= exp; i++) {
            result *= base;
        }
        return result;
    }

    public static double power(double base, int exp) {
        System.out.println("-> Executing: Custom double power()");
        double result = 1.0;
        for (int i = 1; i <= exp; i++) {
            result *= base;
        }
        return result;
    }
}

public class MethodOverloading {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Method Overloading & Math Class Implementation ===");

        System.out.println("\n--- Testing Absolute Value ---");
        System.out.print("Enter an integer value (e.g., -5): ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input! Expected an integer.");
            return;
        }
        int iNum = sc.nextInt();
        
        System.out.print("Enter a double value (e.g., -12.45): ");
        if (!sc.hasNextDouble()) {
            System.out.println("Invalid input! Expected a double.");
            return;
        }
        double dNum = sc.nextDouble();

        System.out.println("\nResults for Absolute Value:");
        System.out.println("Custom (int):    " + MyMath.absolute(iNum));
        System.out.println("Math.abs (int):  " + Math.abs(iNum));
        
        System.out.println("Custom (double): " + MyMath.absolute(dNum));
        System.out.println("Math.abs (double): " + Math.abs(dNum));

        System.out.println("\n--- Testing Power Function ---");
        System.out.print("Enter an integer base: ");
        int iBase = sc.nextInt();
        
        System.out.print("Enter a double base: ");
        double dBase = sc.nextDouble();
        
        System.out.print("Enter an integer exponent: ");
        int exp = sc.nextInt();

        System.out.println("\nResults for Power Function:");
        System.out.println("Custom (int^exp):    " + MyMath.power(iBase, exp));
        System.out.println("Math.pow (int, exp): " + Math.pow(iBase, exp));

        System.out.println("Custom (double^exp): " + MyMath.power(dBase, exp));
        System.out.println("Math.pow (double, exp): " + Math.pow(dBase, exp));

        sc.close();
        System.out.println("\nPractical No. 3 execution finished.");
    }
}