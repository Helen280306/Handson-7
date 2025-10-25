import java.util.*;

public class InstanceMembersPractice {
    public static void main(String[] args) {

        System.out.println("=== INSTANCE VARIABLES BASICS ===");

        BankAccount acc1 = new BankAccount("A001", "Naomi Miracle", 1_000_000, "Savings");
        BankAccount acc2 = new BankAccount("A002", "Airlangga Kendrick", 2_500_000, "Checking");
        BankAccount acc3 = new BankAccount("A003", "Ronaldo Worabai", 5_000_000, "Savings");

        acc1.displayBalance();
        acc2.displayBalance();
        acc3.displayBalance();

        acc1.deposit(500_000);
        acc2.withdraw(1_000_000);
        acc3.deposit(1_500_000);

        System.out.println("\nSetelah transaksi:");
        acc1.displayBalance();
        acc2.displayBalance();
        acc3.displayBalance();

        System.out.println("\n === INSTANCE METHODS ADVANCED ===");

        System.out.println(acc1.getAccountInfo());
        System.out.println("Bunga yang didapat: Rp " + acc1.calculateInterest(5.0));

        System.out.println("\n === METHOD INTERACTION ===");

        acc1.deposit(200_000).withdraw(100_000).displayBalance();

        System.out.println("\n === OBJECT COLLABORATION ===");

        acc1.transfer(acc2, 250_000);

        acc1.printStatement();
        acc2.printStatement();

        Customer c1 = new Customer("C001", "Lagertha Yuna", "08123456789", "lagertha@gmail.com");
        c1.addAccount(acc1);
        c1.addAccount(acc3);
        c1.displayCustomerInfo();
    }
}

class BankAccount {
    private String accountNumber;
    private String accountName;
    private double balance;
    private String accountType;
    private boolean isActive;
    private List<Transaction> transactions = new ArrayList<>();

    public BankAccount(String accountNumber, String accountName, double balance, String accountType) {
        this.accountNumber = accountNumber;
        this.accountName = accountName;
        this.balance = balance;
        this.accountType = accountType;
        this.isActive = true;
    }

    public BankAccount deposit(double amount) {
        if (!isActive) {
            System.out.println("Akun tidak aktif");
            return this;
        }
        balance += amount;
        transactions.add(new Transaction("Deposit", amount, "Setoran ke akun"));
        return this;
    }

    public BankAccount withdraw(double amount) {
        if (!isActive) {
            System.out.println("Akun tidak aktif");
            return this;
        }
        if (canWithdraw(amount)) {
            balance -= amount;
            transactions.add(new Transaction("Withdrawal", amount, "Penarikan uang"));
        } else {
            System.out.println("Saldo tidak cukup untuk menarik Rp " + amount);
        }
        return this;
    }

    public void transfer(BankAccount target, double amount) {
        if (canWithdraw(amount)) {
            this.balance -= amount;
            target.balance += amount;
            this.transactions.add(new Transaction("Transfer Out", amount, "Transfer ke " + target.accountName));
            target.transactions.add(new Transaction("Transfer In", amount, "Transfer dari " + this.accountName));
            System.out.println("Transfer Rp " + amount + " berhasil dari " + accountName + " ke " + target.accountName);
        } else {
            System.out.println("Transfer gagal: saldo tidak cukup.");
        }
    }

    public double calculateInterest(double rate) {
        return balance * (rate / 100);
    }

    public boolean canWithdraw(double amount) {
        return balance >= amount;
    }

    public String getAccountStatus() {
        return isActive ? "Active" : "Inactive";
    }

    public String getAccountInfo() {
        return String.format("Account %s (%s): Rp %.2f [%s, %s]",
                accountNumber, accountName, balance, accountType, getAccountStatus());
    }

    public void displayBalance() {
        System.out.println(accountName + " - Saldo: Rp " + balance);
    }

    public void activateAccount() {
        isActive = true;
    }

    public void deactivateAccount() {
        isActive = false;
    }

    public void printStatement() {
        System.out.println("\n=== STATEMENT " + accountName + " ===");
        for (Transaction t : transactions) {
            System.out.println(t);
        }
        System.out.println("Saldo akhir: Rp " + balance);
    }
}

class Transaction {
    private static int nextId = 1;
    private int transactionId;
    private String type;
    private double amount;
    private Date timestamp;
    private String description;

    public Transaction(String type, double amount, String description) {
        this.transactionId = nextId++;
        this.type = type;
        this.amount = amount;
        this.timestamp = new Date();
        this.description = description;
    }

    @Override
    public String toString() {
        return String.format("[%d] %s Rp %.2f - %s (%s)", transactionId, type, amount, description, timestamp);
    }
}

class Customer {
    private String customerId;
    private String name;
    private String phone;
    private String email;
    private List<BankAccount> accounts = new ArrayList<>();

    public Customer(String customerId, String name, String phone, String email) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public void addAccount(BankAccount account) {
        accounts.add(account);
    }

    public void displayCustomerInfo() {
        System.out.println("\n=== CUSTOMER INFO ===");
        System.out.println("ID: " + customerId);
        System.out.println("Name: " + name);
        System.out.println("Kontak: " + phone + " | " + email);
        System.out.println("Akun yang dimiliki:");
        for (BankAccount acc : accounts) {
            System.out.println(" - " + acc.getAccountInfo());
        }
    }
}