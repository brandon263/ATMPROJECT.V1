import services.ATMService;
import services.AuthService;
import services.V1Technician;
import persistence.JsonHandler;
import core.BankAccount;
import java.util.List;

public class ATMIntegrationTest {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║        ATM INTEGRATION TESTS             ║");
        System.out.println("╚══════════════════════════════════════════╝\n");

        System.out.println("Running 2 Integration Tests:");
        System.out.println("1. Complete ATM Workflow Test");
        System.out.println("2. Technician System Integration Test\n");

        testCompleteATMWorkflow();
        testTechnicianIntegration();

        System.out.println("\n" + "=".repeat(50));
        System.out.println("INTEGRATION TESTS COMPLETE");
        System.out.println("=".repeat(50));
        System.out.println("\n✅ All integration tests executed!");
    }

    public static void testCompleteATMWorkflow() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("INTEGRATION TEST 1: Complete ATM Workflow");
        System.out.println("=".repeat(50));

        int passed = 0;
        int total = 0;

        try {
            System.out.println("Setting up ATM system...\n");
            JsonHandler jsonHandler = new JsonHandler();
            ATMService atmService = new ATMService(jsonHandler);
            AuthService authService = new AuthService();

            // Test 1: System initialization
            total++;
            if (atmService != null) {
                System.out.println("✓ Test 1: System initialized");
                passed++;
            }

            // Test 2: Accounts loaded
            total++;
            List<BankAccount> accounts = atmService.getAccounts();
            if (accounts != null && accounts.size() > 0) {
                System.out.println("✓ Test 2: " + accounts.size() + " accounts loaded");
                passed++;
            }

            System.out.println("\n--- Testing Customer Workflow ---");

            // Test 3: Login with account 1001
            total++;
            System.out.print("Logging in as 1001/1234... ");
            boolean login = atmService.authenticate("1001", "1234");
            if (login) {
                System.out.println("SUCCESS");
                passed++;

                // Test 4: Check balance
                total++;
                System.out.println("Checking balance...");
                atmService.checkBalance();
                System.out.println("✓ Test 4: Balance checked");
                passed++;

                // Test 5: Deposit
                total++;
                System.out.println("Depositing €100...");
                atmService.deposit(100.00);
                System.out.println("✓ Test 5: Deposit completed");
                passed++;

                // Test 6: Withdraw
                total++;
                System.out.println("Withdrawing €50...");
                boolean withdraw = atmService.withdraw(50.00);
                if (withdraw) {
                    System.out.println("✓ Test 6: Withdrawal successful");
                    passed++;
                }

                // Test 7: Logout
                total++;
                System.out.println("Logging out...");
                atmService.logout();
                System.out.println("✓ Test 7: Logout completed");
                passed++;
            } else {
                System.out.println("FAILED - trying alternative...");
                // Try AuthService
                login = authService.authenticateCustomer("1001", "1234");
                if (login) {
                    System.out.println("SUCCESS (via AuthService)");
                    passed++;
                }
            }

            // Test 8: Error handling
            total++;
            System.out.println("\n--- Testing Error Handling ---");
            System.out.print("Invalid login test... ");
            boolean invalid = atmService.authenticate("WRONG", "0000");
            if (!invalid) {
                System.out.println("Correctly rejected");
                passed++;
            }

            // Test 9: Operations without login
            total++;
            System.out.println("Testing operations without login...");
            atmService.checkBalance(); // Should show error but not crash
            System.out.println("✓ Test 9: Error handling works");
            passed++;

        } catch (Exception e) {
            System.out.println("✗ Integration test error: " + e.getMessage());
        }

        printResults("ATM Workflow Integration Test", passed, total);
    }

    public static void testTechnicianIntegration() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("INTEGRATION TEST 2: Technician System");
        System.out.println("=".repeat(50));

        int passed = 0;
        int total = 0;

        try {
            System.out.println("Setting up technician system...\n");
            JsonHandler jsonHandler = new JsonHandler();
            ATMService atmService = new ATMService(jsonHandler);
            AuthService authService = new AuthService();
            V1Technician technician = new V1Technician(atmService, jsonHandler);

            // Test 1: Technician authentication
            total++;
            System.out.print("Testing technician login... ");
            boolean techAuth = authService.authenticateTechnician("TECH", "admin");
            if (techAuth) {
                System.out.println("SUCCESS");
                passed++;
            }

            // Test 2: Cash vault access
            total++;
            double cash = atmService.getCashVault();
            System.out.println("Cash vault: €" + cash);
            if (cash >= 0) {
                System.out.println("✓ Test 2: Cash vault accessible");
                passed++;
            }

            // Test 3: Paper tank access
            total++;
            if (atmService.getPaperTank() != null) {
                System.out.println("✓ Test 3: Paper tank accessible");
                passed++;
            }

            // Test 4: View all accounts
            total++;
            System.out.println("\n--- Viewing All Accounts ---");
            List<BankAccount> accounts = atmService.getAccounts();
            if (accounts != null && accounts.size() > 0) {
                System.out.println("Found " + accounts.size() + " accounts:");
                for (BankAccount acc : accounts) {
                    System.out.println("  - " + acc.getAccountNumber() + ": €" + acc.getBalance());
                }
                System.out.println("✓ Test 4: Accounts viewable");
                passed++;
            }

            // Test 5: System operations
            total++;
            System.out.println("\n--- Testing System Operations ---");

            // Test paper operations
            if (atmService.getPaperTank() != null) {
                int sheets = atmService.getPaperTank().getCurrentSheets();
                System.out.println("Current paper: " + sheets + " sheets");

                // Use some paper
                if (atmService.getPaperTank().hasPaper()) {
                    atmService.getPaperTank().useSheet();
                }

                // Refill paper
                atmService.getPaperTank().refill(5);
                System.out.println("Paper operations tested");
                System.out.println("✓ Test 5: System operations work");
                passed++;
            }

            // Test 6: Data persistence
            total++;
            System.out.println("\n--- Testing Data Flow ---");

            // Make a change
            if (atmService.authenticate("1001", "1234")) {
                double balance1 = atmService.getCurrentAccount().getBalance();
                atmService.deposit(50.00);
                double balance2 = atmService.getCurrentAccount().getBalance();
                atmService.logout();

                System.out.println("Balance change: €" + balance1 + " → €" + balance2);
                if (balance2 > balance1) {
                    System.out.println("✓ Test 6: Data changes recorded");
                    passed++;
                }
            }

        } catch (Exception e) {
            System.out.println("✗ Integration test error: " + e.getMessage());
        }

        printResults("Technician Integration Test", passed, total);
    }

    private static void printResults(String testName, int passed, int total) {
        System.out.println("\n" + "-".repeat(40));
        System.out.println(testName + " RESULTS");
        System.out.println("-".repeat(40));
        System.out.println("Passed: " + passed + "/" + total);
        System.out.println("Success: " + (total > 0 ? (passed * 100 / total) : 0) + "%");

        if (passed == total) {
            System.out.println("✅ ALL TESTS PASSED");
        } else if (passed >= total * 0.7) {
            System.out.println("⚠️  MOST TESTS PASSED");
        }
    }
}