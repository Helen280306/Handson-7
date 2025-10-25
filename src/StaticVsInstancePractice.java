public class StaticVsInstancePractice {
    public static void main(String[] args) {

        System.out.println("=== STATIC VARIABLES DEMO ===");

        Counter c1 = new Counter("Counter-A");
        Counter c2 = new Counter("Counter-B");
        Counter c3 = new Counter("Counter-C");

        c1.displayCounterInfo();
        c2.displayCounterInfo();
        c3.displayCounterInfo();

        System.out.println("Global count (shared): " + Counter.getGlobalCount());

        System.out.println("\n=== STATIC METHODS DEMO ===");

        double circleArea = MathUtils.calculateCircleArea(5);
        double distance = MathUtils.calculateDistance(0, 0, 3, 4);
        boolean primeCheck = MathUtils.isPrime(13);
        int factorial = MathUtils.factorial(5);
        double power = MathUtils.power(2, 10);

        System.out.println("Circle area (r=5): " + circleArea);
        System.out.println("Distance (0,0)-(3,4): " + distance);
        System.out.println("Is 13 prime? " + primeCheck);
        System.out.println("Factorial of 5: " + factorial);
        System.out.println("2^10 = " + power);

        System.out.println("\n=== STATIC VS INSTANCE COMPARISON ===");

        Counter counterA = new Counter("Alpha");
        Counter counterB = new Counter("Beta");

        counterA.incrementInstance();
        counterA.incrementInstance();
        counterB.incrementInstance();

        counterA.displayCounterInfo();
        counterB.displayCounterInfo();
        System.out.println("Global counter shared: " + Counter.getGlobalCount());

        System.out.println("\n=== STATIC INITIALIZATION ===");

        DatabaseConnection conn1 = DatabaseConnection.getConnection();
        DatabaseConnection conn2 = DatabaseConnection.getConnection();

        conn1.connect();
        conn2.connect();

        conn1.executeQuery("SELECT * FROM students");
        System.out.println("Active connections: " + DatabaseConnection.getActiveConnectionCount());
        DatabaseConnection.closeAllConnections();

        System.out.println("\n=== BEST PRACTICES ===");

        Student.setUniversityName("Universitas Indonesia");
        Student s1 = new Student("S001", "Helen", "Informatika", 3.9);
        Student s2 = new Student("S002", "Dina", "Akuntansi", 3.5);

        s1.displayStudentInfo();
        s2.displayStudentInfo();

        System.out.println("Total Students: " + Student.getTotalStudents());
    }
}


class Counter {
    static int globalCount = 0;
    static final String APP_NAME = "CounterTrackerApp";
    int instanceCount = 0;
    String counterName;

    static {
        System.out.println("Static block in Counter called — initializing app...");
    }

    public Counter(String counterName) {
        this.counterName = counterName;
        globalCount++;
        instanceCount++;
    }

    public static int getGlobalCount() {
        return globalCount;
    }

    public static void resetGlobalCount() {
        globalCount = 0;
    }

    public static void displayAppInfo() {
        System.out.println("App: " + APP_NAME + " | Global Count: " + globalCount);
    }

    public int getInstanceCount() {
        return instanceCount;
    }

    public void incrementInstance() {
        instanceCount++;
        globalCount++;
    }

    public void displayCounterInfo() {
        System.out.println("[" + counterName + "] Instance Count: " + instanceCount +
                " | Global Count: " + globalCount);
    }
}


class MathUtils {
    static final double PI = 3.14159;
    static final double E = 2.71828;

    private MathUtils() {
        // Private constructor → utility class, tidak boleh di-instantiate
    }

    public static double calculateCircleArea(double radius) {
        return PI * radius * radius;
    }

    public static double calculateDistance(double x1, double y1, double x2, double y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }

    public static boolean isPrime(int number) {
        if (number <= 1) return false;
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) return false;
        }
        return true;
    }

    public static int factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    public static double power(double base, int exponent) {
        return Math.pow(base, exponent);
    }
}


class DatabaseConnection {
    static int maxConnections = 3;
    static int activeConnections = 0;
    static boolean isInitialized;

    String connectionId;
    boolean isConnected;
    String database;

    static {
        System.out.println("Static block in DatabaseConnection — initializing pool...");
        isInitialized = true;
    }

    private DatabaseConnection(String id) {
        this.connectionId = id;
        this.database = "StudentDB";
    }

    public static DatabaseConnection getConnection() {
        if (activeConnections >= maxConnections) {
            System.out.println("Connection limit reached!");
            return null;
        }
        activeConnections++;
        return new DatabaseConnection("Conn-" + activeConnections);
    }

    public static void closeAllConnections() {
        activeConnections = 0;
        System.out.println("All connections closed.");
    }

    public static int getActiveConnectionCount() {
        return activeConnections;
    }

    public void connect() {
        if (!isConnected) {
            isConnected = true;
            System.out.println(connectionId + " connected to " + database);
        }
    }

    public void disconnect() {
        if (isConnected) {
            isConnected = false;
            activeConnections--;
            System.out.println(connectionId + " disconnected.");
        }
    }

    public void executeQuery(String query) {
        if (isConnected) {
            System.out.println(connectionId + " executing: " + query);
        } else {
            System.out.println("Not connected. Cannot execute query.");
        }
    }
}


class Student {
    static String universityName;
    static int totalStudents = 0;

    String studentId;
    String name;
    String major;
    double gpa;

    public Student(String studentId, String name, String major, double gpa) {
        this.studentId = studentId;
        this.name = name;
        this.major = major;
        this.gpa = gpa;
        totalStudents++;
    }

    public static int getTotalStudents() {
        return totalStudents;
    }

    public static void setUniversityName(String name) {
        universityName = name;
    }

    public static String getUniversityName() {
        return universityName;
    }

    public void updateGPA(double newGPA) {
        if (newGPA >= 0 && newGPA <= 4.0) {
            this.gpa = newGPA;
        }
    }

    public boolean isHonorStudent() {
        return gpa >= 3.7;
    }

    public void displayStudentInfo() {
        System.out.println("[" + studentId + "] " + name +
                " | " + major + " | GPA: " + gpa +
                " | Honor: " + (isHonorStudent() ? "Yes" : "No") +
                " | University: " + universityName);
    }
}

