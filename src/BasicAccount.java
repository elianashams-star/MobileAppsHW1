public class BasicAccount implements IAccount {
    private final int accountNumber;
    private double balance;
    private final double withdrawalLimit;

    public BasicAccount(int accountNumber, double withdrawalLimit) {
        this.accountNumber = accountNumber;
        this.balance = 0.0;

        if (withdrawalLimit > 0) {
            this.withdrawalLimit = withdrawalLimit;
        } else {
            this.withdrawalLimit = 0.0;
        }
    }

    @Override
    public void Deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    @Override
    public double Withdraw(double amount) {
        if (amount <= 0) return 0.0;

        double requestedCapped = Math.min(amount, withdrawalLimit);

        // credit limit is 0, so cannot go below 0
        double maxWithdraw = balance;

        if (maxWithdraw <= 0) return 0.0;

        double actual = Math.min(requestedCapped, maxWithdraw);
        balance -= actual;
        return actual;
    }

    @Override
    public double GetCurrentBalance() {
        return balance;
    }

    @Override
    public int GetAccountNumber() {
        return accountNumber;
    }
}

