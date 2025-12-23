public class StandardAccount implements IAccount {
    private final int accountNumber;
    private double balance;
    private final double creditLimit; // must be <= 0

    public StandardAccount(int accountNumber, double creditLimit) {
        this.accountNumber = accountNumber;
        this.balance = 0.0;
        this.creditLimit = (creditLimit < 0) ? creditLimit : 0.0;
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

        // Lowest allowed balance is creditLimit (negative or 0)
        double minAllowedBalance = creditLimit;

        // Max we can withdraw without going below minAllowedBalance
        double maxWithdraw = balance - minAllowedBalance;

        if (maxWithdraw <= 0) return 0.0;

        double actual = Math.min(amount, maxWithdraw);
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