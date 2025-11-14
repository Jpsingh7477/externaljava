import java.util.Scanner;

// Custom Exception for insufficient balance
class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String message) {
        super(message);
    }
}

public class main1 {
    private static double balance = 5000.00; // default balance
    private static final int USER_PIN = 1234;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // LOGIN SECTION
            System.out.print("Enter your 4-digit PIN: ");
            String pinInput = sc.nextLine();

            // Validation 1: Check PIN length
            if (pinInput.length() != 4) {
                throw new IllegalArgumentException("PIN must be exactly 4 digits.");
            }

            // Validation 2: Ensure it's a number
            int pin = Integer.parseInt(pinInput);

            // Validation 3: Compare with actual PIN
            if (pin != USER_PIN) {
                throw new SecurityException("Incorrect PIN! Access denied.");
            }

            System.out.println("\nLogin Successful!\n");

            while (true) {
                System.out.println("----- ATM MENU -----");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Exit");
                System.out.print("Enter choice: ");

                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        System.out.println("Your Balance: ₹" + balance);
                        break;

                    case 2:
                        System.out.print("Enter deposit amount: ");
                        double depositAmount = Double.parseDouble(sc.nextLine());

                        if (depositAmount <= 0) {
                            throw new IllegalArgumentException("Deposit amount must be positive.");
                        }

                        balance += depositAmount;
                        System.out.println("Amount Deposited Successfully!");
                        break;

                    case 3:
                        System.out.print("Enter withdrawal amount: ");
                        double withdrawAmount = Double.parseDouble(sc.nextLine());

                        if (withdrawAmount <= 0) {
                            throw new IllegalArgumentException("Withdrawal amount must be positive.");
                        }

                        if (withdrawAmount > balance) {
                            throw new InsufficientBalanceException("Not enough balance for this transaction.");
                        }

                        balance -= withdrawAmount;
                        System.out.println("Withdrawal Successful!");
                        break;

                    case 4:
                        System.out.println("Thank you for using ATM. Goodbye!");
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }

                System.out.println();
            }

        } catch (NumberFormatException e) {
            System.out.println("Input Error: Only numbers are allowed.");
        } catch (IllegalArgumentException e) {
            System.out.println("Validation Error: " + e.getMessage());
        } catch (SecurityException e) {
            System.out.println("Security Error: " + e.getMessage());
        } catch (InsufficientBalanceException e) {
            System.out.println("Transaction Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected Error: " + e.getMessage());
        }

        sc.close();
    }
}
