package services;

import core.*;
import interfaces.Persistence;
import java.util.List;

public class ATMService {
    private List<BankAccount> accounts;
    private PaperTank paperTank;
    private double cashVault;
    private Persistence persistence;
    private BankAccount currentAccount;

    public ATMService(Persistence persistence) {
        this.persistence = persistence;
        this.accounts = persistence.loadAccounts();
        this.paperTank = persistence.loadPaperTank();
        this.cashVault = persistence.loadCashVault();
    }

    public boolean authenticate(String accountNumber, String pin) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber) && acc.authenticate(pin)) {
                this.currentAccount = acc;
                return true;
            }
        }
        return false;
    }

    public void checkBalance() {
        if (currentAccount != null) {
            System.out.println("\n=== ACCOUNT BALANCE ===");
            System.out.println("Account: " + currentAccount.getAccountNumber());
            System.out.println("Holder: " + currentAccount.getAccountHolder());
            System.out.println("Current balance: €" + currentAccount.getBalance());

            if (paperTank.hasPaper()) {
                paperTank.useSheet();
                System.out.println("Receipt printed.");
            }
        } else {
            System.out.println("Error: No active session");
        }
    }

    public boolean withdraw(double amount) {
        if (currentAccount == null) {
            System.out.println("Error: No active session");
            return false;
        }

        if (amount <= 0) {
            System.out.println("Error: Invalid amount");
            return false;
        }

        if (currentAccount.getBalance() < amount) {
            System.out.println("Error: Insufficient funds");
            return false;
        }

        if (cashVault < amount) {
            System.out.println("Error: ATM insufficient cash");
            return false;
        }

        // Process withdrawal
        currentAccount.withdraw(amount);
        cashVault -= amount;

        System.out.println("\n=== WITHDRAWAL SUCCESSFUL ===");
        System.out.println("Amount withdrawn: €" + amount);
        System.out.println("New balance: €" + currentAccount.getBalance());
        System.out.println("Please take your cash.");

        if (paperTank.hasPaper()) {
            paperTank.useSheet();
            System.out.println("Receipt printed.");
        }

        // Save state silently (no output to customer)
        persistence.saveState(accounts, paperTank, cashVault);
        return true;
    }

    public void deposit(double amount) {
        if (currentAccount == null) {
            System.out.println("Error: No active session");
            return;
        }

        if (amount <= 0) {
            System.out.println("Error: Invalid amount");
            return;
        }

        currentAccount.deposit(amount);
        cashVault += amount;

        System.out.println("\n=== DEPOSIT SUCCESSFUL ===");
        System.out.println("Amount deposited: €" + amount);
        System.out.println("New balance: €" + currentAccount.getBalance());

        if (paperTank.hasPaper()) {
            paperTank.useSheet();
            System.out.println("Receipt printed.");
        }

        // Save state silently
        persistence.saveState(accounts, paperTank, cashVault);
    }

    public void transfer(String toAccountNumber, double amount) {
        if (currentAccount == null) {
            System.out.println("Error: No active session");
            return;
        }

        if (amount <= 0) {
            System.out.println("Error: Invalid amount");
            return;
        }

        // Find recipient account
        BankAccount recipient = null;
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber().equals(toAccountNumber)) {
                recipient = acc;
                break;
            }
        }

        if (recipient == null) {
            System.out.println("Error: Recipient account not found");
            return;
        }

        if (currentAccount.getBalance() < amount) {
            System.out.println("Error: Insufficient funds");
            return;
        }

        // Process transfer
        currentAccount.withdraw(amount);
        recipient.deposit(amount);

        System.out.println("\n=== TRANSFER SUCCESSFUL ===");
        System.out.println("To: " + recipient.getAccountHolder());
        System.out.println("Account: " + recipient.getAccountNumber());
        System.out.println("Amount: €" + amount);
        System.out.println("New balance: €" + currentAccount.getBalance());

        if (paperTank.hasPaper()) {
            paperTank.useSheet();
            System.out.println("Receipt printed.");
        }

        // Save state silently
        persistence.saveState(accounts, paperTank, cashVault);
    }

    public void logout() {
        if (currentAccount != null) {
            System.out.println("Thank you for banking with us, " + currentAccount.getAccountHolder() + "!");
            this.currentAccount = null;
        }
    }

    // Getters
    public List<BankAccount> getAccounts() { return accounts; }
    public double getCashVault() { return cashVault; }
    public PaperTank getPaperTank() { return paperTank; }
    public BankAccount getCurrentAccount() { return currentAccount; }
}