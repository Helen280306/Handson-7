import java.time.LocalDate;

public class ConstructorPractice {
    public static void main(String[] args) {

        System.out.println("=== DEFAULT VS CUSTOM CONSTRUCTOR ===");

        SimpleClass s1 = new SimpleClass();
        s1.message();

        Product p1 = new Product("P001", "Laptop", "Gaming Laptop", 15000000, "Electronics", 10, "TechStore");
        p1.displayProductInfo();

        System.out.println("\n=== CONSTRUCTOR OVERLOADING ===");

        Product p2 = new Product("P002", "Keyboard", 500000);
        p2.displayProductInfo();

        Product p3 = new Product(p2);
        p3.displayProductInfo();

        Product p4 = new Product();
        p4.displayProductInfo();

        System.out.println("\n=== KEYWORD THIS ===");

        p1.updateStock(5);
        p1.applyDiscount(10);
        System.out.println("Available? " + p1.isAvailable());

        System.out.println("\n=== CONSTRUCTOR CHAINING ===");

        Employee e1 = new Employee();
        Employee e2 = new Employee("E001", "Rina", "Putri");
        Employee e3 = new Employee("E002", "Andi", "Wijaya", "IT", "Developer", 8000000, LocalDate.of(2020, 5, 10));

        e1.getEmployeeInfo();
        e2.getEmployeeInfo();
        e3.getEmployeeInfo();

        System.out.println("\n=== INITIALIZATION ORDER ===");

        InitializationDemo demo = new InitializationDemo();
    }
}

class SimpleClass {
    String note = "Default constructor otomatis dibuat oleh Java";

    void message() {
        System.out.println(note);
    }
}


class Product {
    String productId;
    String name;
    String description;
    double price;
    String category;
    int inStock;
    String supplier;

    public Product(String productId, String name, String description, double price, String category, int inStock, String supplier) {
        this.productId = productId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.inStock = inStock;
        this.supplier = supplier;
    }

    public Product(String productId, String name, double price) {
        this(productId, name, "No description", price, "General", 0, "Unknown");
    }

    public Product(Product other) {
        this(other.productId, other.name, other.description, other.price, other.category, other.inStock, other.supplier);
    }

    public Product() {
        this("N/A", "Unknown", "No description", 0.0, "Misc", 0, "None");
    }

    public void displayProductInfo() {
        System.out.println("Product: " + name + " (" + productId + ")");
        System.out.println("Description: " + description);
        System.out.println("Price: " + price);
        System.out.println("Category: " + category);
        System.out.println("Stock: " + inStock);
        System.out.println("Supplier: " + supplier);
        System.out.println();
    }

    public void updateStock(int quantity) {
        this.inStock += quantity;
        System.out.println("Stock updated. New stock: " + this.inStock);
    }

    public void applyDiscount(double percentage) {
        this.price -= this.price * (percentage / 100);
        System.out.println("Discount applied. New price: " + this.price);
    }

    public boolean isAvailable() {
        return this.inStock > 0;
    }
}

class Employee {
    String employeeId;
    String firstName;
    String lastName;
    String department;
    String position;
    double salary;
    LocalDate hireDate;

    public Employee() {
        this("E000", "Unknown", "None", "General", "Staff", 5000000, LocalDate.now());
    }

    public Employee(String employeeId, String firstName, String lastName) {
        this(employeeId, firstName, lastName, "General", "Staff", 5000000, LocalDate.now());
    }

    public Employee(String employeeId, String firstName, String lastName, String department,
                    String position, double salary, LocalDate hireDate) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.department = department;
        this.position = position;
        this.salary = salary;
        this.hireDate = hireDate;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public int calculateYearOfService() {
        return LocalDate.now().getYear() - hireDate.getYear();
    }

    public void giveRaise(double percentage) {
        this.salary += this.salary * (percentage / 100);
    }

    public void getEmployeeInfo() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + getFullName());
        System.out.println("Department: " + department);
        System.out.println("Position: " + position);
        System.out.println("Salary: " + salary);
        System.out.println("Hire Date: " + hireDate);
        System.out.println("Years of Service: " + calculateYearOfService());
        System.out.println();
    }
}

class InitializationDemo {
    int x = printInit("Instance variable x initialized");
    String y = "Initial value";

    public InitializationDemo() {
        System.out.println("Inside constructor: InitializationDemo()");
        y = "Updated in constructor";
        System.out.println("y = " + y);
    }

    private int printInit(String msg) {
        System.out.println(msg);
        return 42;
    }
}