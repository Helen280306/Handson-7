public class AccessModifiersPractice {
    public static void main(String[] args) {
        System.out.println("=== MASALAH DENGAN PUBLIC VARIABLES ===");

        BadExample bad = new BadExample("Naomi", 25, 6000000, "naomi@gmail.com");
        bad.showInfo();

        bad.age = -5;
        bad.salary = 0;
        bad.email = "bukan_email";
        System.out.println("\nSetelah data dirusak dari luar:");
        bad.showInfo();

        System.out.println("\n=== ENCAPSULATION SOLUTION ===");

        GoodExample good = new GoodExample("Kendrick", 30, 8000000, "kendrick@gmail.com");
        good.showInfo();

        good.setAge(10);
        good.setEmail("Salah_format");
        good.setSalary(-10000);

        System.out.println("\nSetelah mencoba ubah data invalid:");
        good.showInfo();

        System.out.println("\n=== ACCESS MODIFIER COMBINATIONS ===");

        AccessModifierDemo demo = new AccessModifierDemo();
        demo.testAccess();

        System.out.println("Dari luar class: " + demo.publicField);
        demo.publicMethod();

        System.out.println("\n=== GETTER/SETTER BEST PRACTICES ===");

        BankAccountSecure acc = new BankAccountSecure("123456789", 2000000, "4321");
        acc.deposit(500000);
        acc.withdraw(300000, "4321");
        acc.checkBalance("4321");
        acc.changePin("4321", "9999");
        acc.withdraw(200000, "9999");
        acc.checkBalance("9999");
    }
}

class BadExample {
    public String name;
    public int age;
    public double salary;
    public String email;

    public BadExample(String name, int age, double salary, String email) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.email = email;
    }

    public void showInfo() {
        System.out.println("Nama: " + name);
        System.out.println("Usia: " + age);
        System.out.println("Gaji: " + salary);
        System.out.println("Email: " + email);
    }
}

class GoodExample {
    private String name;
    private int age;
    private double salary;
    private String email;

    public GoodExample(String name, int age, double salary, String email) {
        setName(name);
        setAge(age);
        setSalary(salary);
        setEmail(email);
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public double getSalary() { return salary; }
    public String getEmail() { return email; }

    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            System.out.println("Nama tidak boleh kosong!");
        } else {
            this.name = name;
        }
    }

    public void setAge(int age) {
        if (age < 17 || age > 65) {
            System.out.println("Usia harus antara 17 - 65 tahun!");
        } else {
            this.age = age;
        }
    }

    public void setSalary(double salary) {
        if (salary <= 0) {
            System.out.println("Gaji harus positif!");
        } else {
            this.salary = salary;
        }
    }

    public void setEmail(String email) {
        if (validateEmail(email)) {
            this.email = email;
        } else {
            System.out.println("Format email tidak valid!");
        }
    }

    private boolean validateEmail(String email) {
        return email.contains("@") && email.contains(".");
    }

    public boolean isRetirementAge() {
        return age >= 60;
    }

    public double calculateTax() {
        return salary * 0.05;
    }

    public void showInfo() {
        System.out.println("Nama: " + name);
        System.out.println("Usia: " + age + (isRetirementAge() ? " (pensiun)" : ""));
        System.out.println("Gaji: " + salary + " | Pajak: " + calculateTax());
        System.out.println("Email: " + email);
    }
}

class BankAccountSecure {
    private String accountNumber;
    private double balance;
    private String pin;
    private boolean isLocked = false;

    public BankAccountSecure(String accountNumber, double balance, String pin) {
        if (accountNumber == null || accountNumber.isEmpty() || pin == null || pin.length() != 4) {
            throw new IllegalArgumentException("Nomor akun atau PIN tidak valid!");
        }
        this.accountNumber = accountNumber;
        this.balance = Math.max(balance, 0);
        this.pin = pin;
    }

    public void deposit(double amount) {
        if (isValidAmount(amount)) {
            balance += amount;
            System.out.println("Setor berhasil: +" + amount);
        }
    }

    public void withdraw(double amount, String pin) {
        if (validatePin(pin) && isValidAmount(amount)) {
            if (balance >= amount) {
                balance -= amount;
                System.out.println("Tarik tunai: -" + amount);
            } else {
                System.out.println("Saldo tidak cukup!");
            }
        }
    }

    public void checkBalance(String pin) {
        if (validatePin(pin)) {
            System.out.println("Saldo: " + balance);
        }
    }

    public void changePin(String oldPin, String newPin) {
        if (validatePin(oldPin) && newPin.length() == 4) {
            this.pin = newPin;
            System.out.println("PIN berhasil diganti.");
        } else {
            System.out.println("PIN lama salah atau PIN baru tidak valid!");
        }
    }

    private boolean validatePin(String pin) {
        if (isLocked) {
            System.out.println("Akun terkunci!");
            return false;
        }
        boolean valid = this.pin.equals(pin);
        if (!valid) {
            System.out.println("PIN salah!");
        }
        return valid;
    }

    private boolean isValidAmount(double amount) {
        if (amount <= 0) {
            System.out.println("Jumlah tidak valid!");
            return false;
        }
        return true;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountStatus() {
        return isLocked ? "Locked" : "Active";
    }
}

class AccessModifierDemo {
    private String privateField = "Private";
    protected String protectedField = "Protected";
    String defaultField = "Default"; // default (package-private)
    public String publicField = "Public";

    private void privateMethod() {
        System.out.println("Private method called");
    }

    protected void protectedMethod() {
        System.out.println("Protected method called");
    }

    void defaultMethod() {
        System.out.println("Default method called");
    }

    public void publicMethod() {
        System.out.println("Public method called");
    }

    public void testAccess() {
        System.out.println("=== Akses dari dalam class ===");
        System.out.println(privateField + ", " + protectedField + ", " + defaultField + ", " + publicField);
        privateMethod();
        protectedMethod();
        defaultMethod();
        publicMethod();
        System.out.println("==============================");
    }
}
