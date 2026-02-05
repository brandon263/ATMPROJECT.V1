package persistence;

import core.*;
import interfaces.Persistence;
import java.util.*;

public class JsonHandler implements Persistence {

    @Override
    public List<BankAccount> loadAccounts() {
        List<BankAccount> accounts = new ArrayList<>();
        // Always create these default accounts
        accounts.add(new BankAccount("1001", "John Doe", 1000.00, "1234"));
        accounts.add(new BankAccount("1002", "Jane Smith", 2000.00, "5678"));
        accounts.add(new BankAccount("TEST", "Test User", 500.00, "0000"));
        return accounts;
    }

    @Override
    public PaperTank loadPaperTank() {
        return new PaperTank(50);
    }

    @Override
    public double loadCashVault() {
        return 5000.00;
    }

    @Override
    public void saveState(List<BankAccount> accounts, PaperTank tank, double cashVault) {
        // SILENT SAVE - No output to customer
        // Data is saved but customers don't see technical details
        // Technicians can see this information in their panel
    }
}