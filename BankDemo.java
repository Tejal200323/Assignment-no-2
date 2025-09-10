public class BankDemo {
    public static void main(String[] args) {
        BankAccount.displayBankName();

        BankAccount account = new BankAccount("Rohit", 5000);
        account.printAccountDetails();
    }
}

class BankAccount {
    private String accountHolder;
    private double balance;
    private static String bankName = "CDAC Bank";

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

    public static void displayBankName() {
        System.out.println("Bank Name: " + bankName);
    }

    public void printAccountDetails() {
        System.out.println("Account Holder: " + accountHolder + ", Balance: " + balance);
    }
}

