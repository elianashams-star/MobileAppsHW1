import java.util.ArrayList;
import java.util.List;

public class Bank implements IBank {
    private final List<IAccount> accounts;

    public Bank() {
        accounts = new ArrayList<>();
    }

    @Override
    public void OpenAccount(IAccount account) {
        if (account != null) {
            accounts.add(account);
        }
    }

    @Override
    public void CloseAccount(int accountNumber) {
        IAccount found = null;

        for (IAccount acc : accounts) {
            if (acc.GetAccountNumber() == accountNumber) {
                found = acc;
                break;
            }
        }

        if (found == null) return;

        if (found.GetCurrentBalance() >= 0) {
            accounts.remove(found);
        } else {
            System.out.println("Account " + accountNumber + " is not closed due to debt");
        }
    }

    @Override
    public List<IAccount> GetAllAccounts() {
        return new ArrayList<>(accounts);
    }

    @Override
    public List<IAccount> GetAllAccountsInDebt() {
        List<IAccount> result = new ArrayList<>();
        for (IAccount acc : accounts) {
            if (acc.GetCurrentBalance() < 0) {
                result.add(acc);
            }
        }
        return result;
    }

    @Override
    public List<IAccount> GetAllAccountsWithBalance(double balance) {
        List<IAccount> result = new ArrayList<>();
        for (IAccount acc : accounts) {
            if (acc.GetCurrentBalance() > balance) {
                result.add(acc);
            }
        }
        return result;
    }
}