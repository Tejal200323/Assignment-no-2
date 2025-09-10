public class BankSystem {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("Rohit", 5000);
        BankAccount acc2 = new BankAccount("Priya", 15000);

        acc1.printAccountDetails();
        acc2.printAccountDetails();
    }
}

class BankAccount {
    private String name;
    private double balance;
    private static double interestRate;

    static {
        interestRate = 4.0;
        System.out.println("Bank Interest Rate Initialized: " + interestRate + "%");
    }

    public BankAccount(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public static double getInterestRate() {
        return interestRate;
    }

    public static void setInterestRate(double interestRate) {
        BankAccount.interestRate = interestRate;
    }

    public void printAccountDetails() {
        System.out.println("Account: Name=" + name + ", Balance=" + balance + ", Interest Rate=" + interestRate + "%");
    }
}

