import persistence.JsonHandler;
import services.*;
import java.util.Scanner;

public class MainV1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        JsonHandler jsonHandler = new JsonHandler();
        ATMService atmService = new ATMService(jsonHandler);
        AuthService authService = new AuthService();

        // Create V1 Technician (Read-Only)
        V1Technician v1Technician = new V1Technician(atmService, jsonHandler);

        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║        V1 ATM SYSTEM (READ-ONLY)         ║");
        System.out.println("║     Technician Access: View Only         ║");
        System.out.println("╚══════════════════════════════════════════╝\n");

        System.out.println("TEST CREDENTIALS:");
        System.out.println("CUSTOMERS:");
        System.out.println("  - 1001 / 1234");
        System.out.println("  - 1002 / 5678");
        System.out.println("  - TEST / 0000");
        System.out.println("\nV1 TECHNICIAN (READ-ONLY):");
        System.out.println("  - V1-TECH / v1pass");
        System.out.println();

        while (true) {
            System.out.println("=== V1 SYSTEM MAIN MENU ===");
            System.out.println("1. Customer Login");
            System.out.println("2. V1 Technician Login (Read-Only)");
            System.out.println("3. Exit System");
            System.out.print("Select (1-3): ");

            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                handleCustomerLogin(atmService, authService, scanner);
            } else if (choice.equals("2")) {
                handleV1TechnicianLogin(authService, v1Technician, scanner);
            } else if (choice.equals("3")) {
                System.out.println("\nThank you for using V1 ATM System. Goodbye!");
                break;
            } else {
                System.out.println("Invalid option. Please try again.");
            }
        }
        scanner.close();
    }

    private static void handleCustomerLogin(ATMService atmService, AuthService authService, Scanner scanner) {
        System.out.println("\n=== CUSTOMER LOGIN ===");
        System.out.print("Account Number: ");
        String account = scanner.nextLine().trim();

        System.out.print("PIN: ");
        String pin = scanner.nextLine().trim();

        boolean authenticated = atmService.authenticate(account, pin) ||
                authService.authenticateCustomer(account, pin);

        if (authenticated) {
            System.out.println("\n✓ Login successful!");
            handleCustomerSession(atmService, scanner);
        } else {
            System.out.println("✗ Login failed. Try: 1001/1234 or TEST/0000");
        }
    }

    private static void handleCustomerSession(ATMService atmService, Scanner scanner) {
        boolean inSession = true;

        while (inSession) {
            System.out.println("\n=== ATM SERVICES ===");
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw Cash");
            System.out.println("3. Deposit Funds");
            System.out.println("4. Transfer Money");
            System.out.println("5. Logout");
            System.out.print("Select (1-5): ");

            String option = scanner.nextLine().trim();

            switch (option) {
                case "1":
                    atmService.checkBalance();
                    break;

                case "2":
                    System.out.print("Amount to withdraw: €");
                    try {
                        double amount = Double.parseDouble(scanner.nextLine());
                        atmService.withdraw(amount);
                    } catch (Exception e) {
                        System.out.println("Invalid amount.");
                    }
                    break;

                case "3":
                    System.out.print("Amount to deposit: €");
                    try {
                        double amount = Double.parseDouble(scanner.nextLine());
                        atmService.deposit(amount);
                    } catch (Exception e) {
                        System.out.println("Invalid amount.");
                    }
                    break;

                case "4":
                    System.out.print("Recipient account number: ");
                    String toAccount = scanner.nextLine().trim();
                    System.out.print("Amount to transfer: €");
                    try {
                        double amount = Double.parseDouble(scanner.nextLine());
                        atmService.transfer(toAccount, amount);
                    } catch (Exception e) {
                        System.out.println("Invalid amount.");
                    }
                    break;

                case "5":
                    atmService.logout();
                    inSession = false;
                    System.out.println("\nReturning to main menu...");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static void handleV1TechnicianLogin(AuthService authService, V1Technician technician, Scanner scanner) {
        System.out.println("\n=== V1 TECHNICIAN LOGIN ===");
        System.out.println("ACCESS LEVEL: READ-ONLY");
        System.out.print("Technician ID: ");
        String id = scanner.nextLine().trim();

        System.out.print("Password: ");
        String password = scanner.nextLine().trim();

        // V1 technician credentials
        if (id.equals("V1-TECH") && password.equals("v1pass")) {
            System.out.println("\n✓ V1 Technician access granted!");
            System.out.println("WARNING: This is a READ-ONLY system.");
            System.out.println("You can view information but cannot make changes.");
            technician.handleManagementMenu();
        } else {
            System.out.println("✗ Access denied. Use: V1-TECH / v1pass");
        }
    }
}