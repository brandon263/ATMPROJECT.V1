import core.BankAccount;
import core.PaperTank;

public class ATMUnitTests {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║           ATM UNIT TESTS                 ║");
        System.out.println("╚══════════════════════════════════════════╝\n");

        System.out.println("Running 2 Unit Tests:");
        System.out.println("1. BankAccount Class Tests");
        System.out.println("2. PaperTank Class Tests\n");

        testBankAccount();
        testPaperTank();

        System.out.println("\n" + "=".repeat(50));
        System.out.println("UNIT TESTS COMPLETE");
        System.out.println("=".repeat(50));
    }

    public static void testBankAccount() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("UNIT TEST 1: BankAccount Class");
        System.out.println("=".repeat(40));

        int passed = 0;
        int total = 0;

        try {
            // Test 1: Create account
            total++;
            BankAccount account = new BankAccount("TEST001", "John Doe", 1000.00, "1234");
            if (account != null) {
                System.out.println("✓ Test 1: Account created");
                passed++;
            }

            // Test 2: Get account details
            total++;
            if ("TEST001".equals(account.getAccountNumber())) {
                System.out.println("✓ Test 2: Account number correct");
                passed++;
            }

            // Test 3: Authentication correct PIN
            total++;
            if (account.authenticate("1234")) {
                System.out.println("✓ Test 3: Correct PIN accepted");
                passed++;
            }

            // Test 4: Authentication wrong PIN
            total++;
            if (!account.authenticate("9999")) {
                System.out.println("✓ Test 4: Wrong PIN rejected");
                passed++;
            }

            // Test 5: Deposit money
            total++;
            double initial = account.getBalance();
            account.deposit(500.00);
            if (account.getBalance() == initial + 500.00) {
                System.out.println("✓ Test 5: Deposit successful");
                passed++;
            }

            // Test 6: Withdraw money
            total++;
            initial = account.getBalance();
            boolean result = account.withdraw(200.00);
            if (result && account.getBalance() == initial - 200.00) {
                System.out.println("✓ Test 6: Withdrawal successful");
                passed++;
            }

            // Test 7: Insufficient funds
            total++;
            initial = account.getBalance();
            result = account.withdraw(initial + 1000.00);
            if (!result && account.getBalance() == initial) {
                System.out.println("✓ Test 7: Insufficient funds blocked");
                passed++;
            }

            // Test 8: Set balance
            total++;
            account.setBalance(2500.00);
            if (account.getBalance() == 2500.00) {
                System.out.println("✓ Test 8: Set balance works");
                passed++;
            }

        } catch (Exception e) {
            System.out.println("✗ Test error: " + e.getMessage());
        }

        printResults("BankAccount Unit Test", passed, total);
    }

    public static void testPaperTank() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("UNIT TEST 2: PaperTank Class");
        System.out.println("=".repeat(40));

        int passed = 0;
        int total = 0;

        try {
            // Test 1: Create paper tank
            total++;
            PaperTank tank = new PaperTank(10);
            if (tank != null) {
                System.out.println("✓ Test 1: PaperTank created");
                passed++;
            }

            // Test 2: Initial count
            total++;
            if (tank.getCurrentSheets() == 10) {
                System.out.println("✓ Test 2: Initial paper count correct");
                passed++;
            }

            // Test 3: Has paper
            total++;
            if (tank.hasPaper()) {
                System.out.println("✓ Test 3: Paper available");
                passed++;
            }

            // Test 4: Use sheet
            total++;
            int before = tank.getCurrentSheets();
            tank.useSheet();
            if (tank.getCurrentSheets() == before - 1) {
                System.out.println("✓ Test 4: Sheet used");
                passed++;
            }

            // Test 5: Refill paper
            total++;
            before = tank.getCurrentSheets();
            tank.refill(5);
            if (tank.getCurrentSheets() == before + 5) {
                System.out.println("✓ Test 5: Paper refilled");
                passed++;
            }

            // Test 6: Use all paper
            total++;
            while (tank.hasPaper()) {
                tank.useSheet();
            }
            if (!tank.hasPaper()) {
                System.out.println("✓ Test 6: All paper used");
                passed++;
            }

            // Test 7: Use when empty
            total++;
            int emptyCount = tank.getCurrentSheets();
            tank.useSheet(); // Should not crash
            if (tank.getCurrentSheets() == emptyCount) {
                System.out.println("✓ Test 7: No error when empty");
                passed++;
            }

        } catch (Exception e) {
            System.out.println("✗ Test error: " + e.getMessage());
        }

        printResults("PaperTank Unit Test", passed, total);
    }

    private static void printResults(String testName, int passed, int total) {
        System.out.println("\n" + "-".repeat(40));
        System.out.println(testName + " RESULTS");
        System.out.println("-".repeat(40));
        System.out.println("Passed: " + passed + "/" + total);
        System.out.println("Success: " + (total > 0 ? (passed * 100 / total) : 0) + "%");

        if (passed == total) {
            System.out.println("✅ ALL TESTS PASSED");
        }
    }
}
