public class Main {
    public static void main(String[] args) {
        IAccount standard = new StandardAccount(1, -100);
        IAccount basic = new BasicAccount(2, 100);
        IAccount premium = new PremiumAccount(3);

        IBank bank = new Bank();
        bank.OpenAccount(standard);
        bank.OpenAccount(basic);
        bank.OpenAccount(premium);

        System.out.println("Depositing 1000 in each account...");
        standard.Deposit(1000);
        basic.Deposit(1000);
        premium.Deposit(1000);

        System.out.println("Withdrawing 3000 from each account...");
        System.out.println("Standard withdrew " + standard.Withdraw(3000));
        System.out.println("Basic withdrew " + basic.Withdraw(3000));
        System.out.println("Premium withdrew " + premium.Withdraw(3000));

        System.out.println("Final balances:");
        System.out.println("Standard: " + standard.GetCurrentBalance());
        System.out.println("Basic: " + basic.GetCurrentBalance());
        System.out.println("Premium: " + premium.GetCurrentBalance());
    }
}