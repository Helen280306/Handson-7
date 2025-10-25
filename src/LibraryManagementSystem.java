import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.ArrayList;

public class LibraryManagementSystem {
    public static void main(String[] args) {
        System.out.println("=== LIBRARY MANAGEMENT SYSTEM ===");

        Library library = new Library("Perpustakaan Kota", 7, 3);

        library.addBook(new Book("978-01", "Pemrograman Java", "Andi", "Informatika", 2020, BookCategory.SCIENCE));
        library.addBook(new Book("978-02", "Sejarah Dunia", "Budi", "Gramedia", 2015, BookCategory.HISTORY));
        library.addBook(new Book("978-03", "Biografi Einstein", "Citra", "Erlangga", 2010, BookCategory.BIOGRAPHY));

        Member m1 = new Member("M001", "Helen", "helen@gmail.com", "08123456789", "Medan", MembershipType.STUDENT);
        Member m2 = new Member("M002", "Riko", "riko@yahoo.com", "08234567890", "Jakarta", MembershipType.PUBLIC);
        library.registerMember(m1);
        library.registerMember(m2);

        library.borrowBook("M001", "978-01");
        library.borrowBook("M001", "978-02");

        library.returnBook("M001", "978-01", LocalDate.now().plusDays(10));

        library.displayLibraryStats();
        library.generatePopularBooksReport();
        library.generateActiveMembersReport();
        library.generateOverdueReport();
    }
}

// ====================== CLASS BOOK ======================
class Book {
    private String isbn, title, author, publisher;
    private int yearPublished;
    private BookCategory category;
    private boolean isAvailable;
    private int borrowCount;

    private static int totalBooks = 0;

    public Book(String isbn, String title, String author, String publisher, int year, BookCategory category) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.yearPublished = year;
        this.category = category;
        this.isAvailable = true;
        totalBooks++;
    }

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { this.isAvailable = available; }

    public void borrowBook() {
        if (isAvailable) {
            isAvailable = false;
            borrowCount++;
        }
    }

    public void returnBook() {
        isAvailable = true;
    }

    public int getPopularityScore() {
        return borrowCount;
    }

    public void displayBookInfo() {
        System.out.println(title + " (" + yearPublished + ") - " + author + " | " + category);
    }

    public boolean isClassic() {
        return LocalDate.now().getYear() - yearPublished > 20;
    }

    public int getAgeInYears() {
        return LocalDate.now().getYear() - yearPublished;
    }

    public static int getTotalBooks() { return totalBooks; }
}

class Member {
    private String memberId, name, email, phone, address;
    private LocalDate joinDate;
    private MembershipType membershipType;
    private boolean isActive;
    private int borrowedBooks;

    private static int totalMembers = 0;
    private static final int MAX_BOOKS_ALLOWED = 3;

    public Member(String memberId, String name, String email, String phone, String address, MembershipType type) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.membershipType = type;
        this.joinDate = LocalDate.now();
        this.isActive = true;
        totalMembers++;
    }

    public String getId() { return memberId; }
    public String getName() { return name; }
    public boolean canBorrowMore() { return borrowedBooks < MAX_BOOKS_ALLOWED; }

    public void borrowOneBook() { borrowedBooks++; }
    public void returnOneBook() { borrowedBooks--; }

    public long calculateMembershipDuration() {
        return ChronoUnit.DAYS.between(joinDate, LocalDate.now());
    }

    public void upgradeMembership() {
        if (membershipType == MembershipType.STUDENT) {
            membershipType = MembershipType.PUBLIC;
            System.out.println(name + " telah upgrade membership menjadi " + membershipType);
        }
    }

    public boolean isActive() { return isActive; }

    public static int getTotalMembers() { return totalMembers; }
}

class BorrowRecord {
    private static int totalRecords = 0;

    private String recordId, memberId, isbn;
    private LocalDate borrowDate, dueDate, returnDate;
    private double fine;

    public BorrowRecord(String memberId, String isbn, int loanPeriodDays) {
        this.recordId = "R" + (++totalRecords);
        this.memberId = memberId;
        this.isbn = isbn;
        this.borrowDate = LocalDate.now();
        this.dueDate = borrowDate.plusDays(loanPeriodDays);
        this.fine = 0.0;
    }

    public void returnBook(LocalDate returnDate, double finePerDay) {
        this.returnDate = returnDate;
        if (isOverdue()) calculateFine(finePerDay);
    }

    public boolean isOverdue() {
        if (returnDate == null) return false;
        return returnDate.isAfter(dueDate);
    }

    public void calculateFine(double finePerDay) {
        long daysLate = ChronoUnit.DAYS.between(dueDate, returnDate);
        fine = daysLate * finePerDay;
    }

    public double getFine() { return fine; }
    public String getIsbn() { return isbn; }
    public String getMemberId() { return memberId; }
}

class Library {
    private static String libraryName;
    private static final double FINE_PER_DAY = 2000.0;

    private List<Book> books;
    private List<Member> members;
    private List<BorrowRecord> borrowRecords;

    private int maxBooksPerMember;
    private int loanPeriodDays;

    public Library(String name, int loanPeriodDays, int maxBooksPerMember) {
        libraryName = name;
        this.loanPeriodDays = loanPeriodDays;
        this.maxBooksPerMember = maxBooksPerMember;
        books = new ArrayList<>();
        members = new ArrayList<>();
        borrowRecords = new ArrayList<>();
    }

    public void addBook(Book b) { books.add(b); }

    public void removeBook(String isbn) {
        books.removeIf(b -> b.getIsbn().equals(isbn));
    }

    public Book searchBook(String isbn) {
        for (Book b : books)
            if (b.getIsbn().equals(isbn)) return b;
        return null;
    }

    public void registerMember(Member m) { members.add(m); }

    public Member getMemberById(String id) {
        for (Member m : members)
            if (m.getId().equals(id)) return m;
        return null;
    }

    public void borrowBook(String memberId, String isbn) {
        Member m = getMemberById(memberId);
        Book b = searchBook(isbn);
        if (m != null && b != null && b.isAvailable() && m.canBorrowMore()) {
            b.borrowBook();
            m.borrowOneBook();
            borrowRecords.add(new BorrowRecord(memberId, isbn, loanPeriodDays));
            System.out.println(m.getName() + " meminjam buku " + b.getTitle());
        } else {
            System.out.println("Gagal meminjam buku " + (b != null ? b.getTitle() : isbn));
        }
    }

    public void returnBook(String memberId, String isbn, LocalDate returnDate) {
        for (BorrowRecord r : borrowRecords) {
            if (r.getIsbn().equals(isbn) && r.getMemberId().equals(memberId)) {
                r.returnBook(returnDate, FINE_PER_DAY);
                Book b = searchBook(isbn);
                if (b != null) b.returnBook();
                Member m = getMemberById(memberId);
                if (m != null) m.returnOneBook();
                System.out.println("Buku " + b.getTitle() + " dikembalikan dengan denda Rp" + r.getFine());
                return;
            }
        }
        System.out.println("Data peminjaman tidak ditemukan!");
    }

    public void generatePopularBooksReport() {
        System.out.println("\n=== LAPORAN: Buku Terpopuler ===");
        for (Book b : books)
            b.displayBookInfo();
    }

    public void generateActiveMembersReport() {
        System.out.println("\n=== LAPORAN: Member Aktif ===");
        for (Member m : members)
            if (m.isActive())
                System.out.println(m.getName());
    }

    public void generateOverdueReport() {
        System.out.println("\n=== LAPORAN: Buku Terlambat ===");
        for (BorrowRecord r : borrowRecords)
            if (r.isOverdue())
                System.out.println("Member " + r.getMemberId() + " terlambat mengembalikan buku " + r.getIsbn());
    }

    public void displayLibraryStats() {
        System.out.println("\n=== STATISTIK PERPUSTAKAAN ===");
        System.out.println("Nama: " + libraryName);
        System.out.println("Total Buku: " + books.size());
        System.out.println("Total Member: " + members.size());
        System.out.println("Total Peminjaman: " + borrowRecords.size());
    }
}

class LibraryUtils {
    public static final double FINE_PER_DAY = 2000.0;

    private LibraryUtils() {}

    public static boolean isValidISBN(String isbn) {
        return isbn != null && isbn.length() >= 5;
    }

    public static boolean isValidEmail(String email) {
        return email.contains("@") && email.contains(".");
    }

    public static String formatDate(LocalDate date) {
        return date.toString();
    }

    public static double calculateLateFee(long daysLate) {
        return daysLate * FINE_PER_DAY;
    }
}

enum BookCategory {
    FICTION, NON_FICTION, SCIENCE, HISTORY, BIOGRAPHY
}

enum MembershipType {
    STUDENT, FACULTY, PUBLIC
}