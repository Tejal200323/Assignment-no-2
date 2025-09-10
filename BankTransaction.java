public class BankTransaction {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("Rohit", 5000);
        BankAccount acc2 = new BankAccount("Priya", 15000);

        acc1.deposit(2000);
        acc1.withdraw(1000);

        acc2.deposit(5000);
        acc2.withdraw(20000); // Insufficient balance

        acc1.printAccountDetails();
        acc2.printAccountDetails();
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

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient balance for " + accountHolder);
        }
    }

    public void printAccountDetails() {
        System.out.println("Account Holder: " + accountHolder + ", Balance: " + balance);
    }
}

