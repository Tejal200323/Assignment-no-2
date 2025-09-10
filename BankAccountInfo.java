public class BankAccountInfo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("Rohit", 5000.0);

        account.printAccountDetails();
    }
}
class BankAccount {
    private String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void printAccountDetails() {
        System.out.println("Account Holder: " + accountHolder + ", Balance: " + balance);
    }
}


