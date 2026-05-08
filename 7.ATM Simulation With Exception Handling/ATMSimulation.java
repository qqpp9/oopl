import java.util.Scanner;

public class ATMSimulation {
    private double balance;

    public ATMSimulation(double initialBalance) {
        this.balance = initialBalance;
    }

    public void deposit(double amount) throws IllegalArgumentException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        balance += amount;
        System.out.printf("Successfully deposited: %.2f\n", amount);
    }

    public void withdraw(double amount) throws ArithmeticException, IllegalArgumentException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        if (amount > balance) {
            throw new ArithmeticException("Insufficient funds! Current balance: " + balance);
        }
        balance -= amount;
        System.out.printf("Successfully withdrawn: %.2f\n", amount);
    }

    public void checkBalance() {
        System.out.printf("Current Account Balance: %.2f\n", balance);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ATMSimulation atm = new ATMSimulation(10000.00); // Start with 10,000
        int choice;

        System.out.println("=== Welcome to the Java Bank ATM ===");

        while (true) {
            System.out.println("\n--- ATM Menu ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Please enter your choice: ");

            try {
              
                if (!sc.hasNextInt()) {
                    throw new IllegalArgumentException("Invalid menu option. Please enter a number (1-4).");
                }
                choice = sc.nextInt();

                if (choice == 4) {
                    System.out.println("Thank you for using our ATM. Goodbye!");
                    break;
                }

                switch (choice) {
                    case 1:
                        atm.checkBalance();
                        break;

                    case 2:
                        System.out.print("Enter deposit amount: ");
                        double dAmount = sc.nextDouble();
                        atm.deposit(dAmount);
                        break;

                    case 3:
                        System.out.print("Enter withdrawal amount: ");
                        double wAmount = sc.nextDouble();
                        atm.withdraw(wAmount);
                        break;

                    default:
                        System.out.println("Error: Please select a valid option (1-4).");
                }
            } 
            catch (ArithmeticException e) {
               
                System.err.println("Transaction Failed: " + e.getMessage());
            } 
            catch (IllegalArgumentException e) {
              
                System.err.println("Input Error: " + e.getMessage());
                sc.nextLine(); 
            } 
            catch (Exception e) {
                
                System.err.println("An unexpected error occurred: " + e.getMessage());
                sc.nextLine(); 
            } 
            finally {
               
                System.out.println("-------------------------------------------");
                System.out.println("Transaction cycle completed.");
            }
        }
        sc.close();
    }
}