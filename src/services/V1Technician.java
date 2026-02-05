package services;

import interfaces.TechActions;
import core.BankAccount;
import persistence.JsonHandler;
import java.util.Scanner;

public class V1Technician implements TechActions {
    private ATMService service;
    private JsonHandler persistence;
    private Scanner scanner;

    public V1Technician(ATMService service, JsonHandler persistence) {
        this.service = service;
        this.persistence = persistence;
        this.scanner = new Scanner(System.in);
    }

    public void handleManagementMenu() {
        boolean sessionActive = true;
        while (sessionActive) {
            System.out.println("\n=== V1 TECHNICIAN PANEL (READ-ONLY) ===");
            System.out.println("1. View ATM Status");
            System.out.println("2. View All Accounts");
            System.out.println("3. View Cash Vault");
            System.out.println("4. View Paper Status");
            System.out.println("5. View System Info");
            System.out.println("6. Exit Read-Only Mode");
            System.out.print("Select: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1": displayMachineStatus(); break;
                case "2": viewAllAccounts(); break;
                case "3": viewCashVault(); break;
                case "4": viewPaperStatus(); break;
                case "5": viewSystemInfo(); break;
                case "6":
                    sessionActive = false;
                    System.out.println("Exiting read-only technician mode...");
                    break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    @Override
    public void displayMachineStatus() {
        System.out.println("\n=== ATM STATUS (V1 READ-ONLY) ===");
        System.out.println("Total Accounts: " + service.getAccounts().size());
        System.out.println("Cash in Vault: €" + service.getCashVault());
        System.out.println("Paper Sheets: " + service.getPaperTank().getCurrentSheets());
        System.out.println("System Mode: V1 (Read-Only)");
    }

    @Override
    public void collectIncome() {
        System.out.println("\nV1 ERROR: Only V2 Technicians can collect money.");
    }

    @Override
    public void refillInventory() {
        System.out.println("\nV1 ERROR: Manual refill only. Upgrade to V2.");
    }

    @Override
    public void refillPaper() {
        System.out.println("\nV1 ERROR: Paper refill requires V2 Technician.");
    }

    @Override
    public void updateFirmware() {
        System.out.println("\nV1 ERROR: Firmware update requires V2 credentials.");
    }

    private void viewAllAccounts() {
        System.out.println("\n=== ALL ACCOUNTS (READ-ONLY) ===");
        for (BankAccount acc : service.getAccounts()) {
            System.out.println("- " + acc.getAccountNumber() + ": " +
                    acc.getAccountHolder() + " - €" + acc.getBalance());
        }
        System.out.println("\n[V1 System: View Only - Cannot Modify]");
    }

    private void viewCashVault() {
        System.out.println("\n=== CASH VAULT (READ-ONLY) ===");
        System.out.println("Current Cash: €" + service.getCashVault());
        System.out.println("[V1 System: View Only - Cannot Collect/Refill]");
    }

    private void viewPaperStatus() {
        System.out.println("\n=== PAPER STATUS (READ-ONLY) ===");
        System.out.println("Sheets Available: " + service.getPaperTank().getCurrentSheets());
        System.out.println("Has Paper: " + (service.getPaperTank().hasPaper() ? "YES" : "NO"));
        System.out.println("[V1 System: View Only - Cannot Refill]");
    }

    private void viewSystemInfo() {
        System.out.println("\n=== SYSTEM INFORMATION (V1) ===");
        System.out.println("ATM Version: V1 (Read-Only)");
        System.out.println("Access Level: View Only");
        System.out.println("Capabilities: Customer Transactions Only");
        System.out.println("Technician Functions: Monitoring Only");
        System.out.println("Upgrade Required for: Cash Collection, Refills, Updates");
    }
}