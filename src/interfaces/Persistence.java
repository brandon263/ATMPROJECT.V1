package interfaces;

import core.BankAccount;
import core.PaperTank;
import java.util.List;

public interface Persistence {
    List<BankAccount> loadAccounts();
    PaperTank loadPaperTank();
    double loadCashVault();
    void saveState(List<BankAccount> accounts, PaperTank tank, double cashVault);
}