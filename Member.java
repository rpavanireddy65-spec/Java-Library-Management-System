import java.util.HashMap;
import java.util.Map;
import java.time.LocalDate;

public class Member {
    private String id;
    private String name;

    // ISBN and issue date
    private HashMap<String, LocalDate> borrowedBooks;

    public Member(String id, String name) {
        this.id = id;
        this.name = name;
        borrowedBooks = new HashMap<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public HashMap<String, LocalDate> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void borrowBook(String isbn, LocalDate issueDate) {
        borrowedBooks.put(isbn, issueDate);
    }

    public void returnBook(String isbn) {
        borrowedBooks.remove(isbn);
    }

    public boolean hasBorrowed(String isbn) {
        return borrowedBooks.containsKey(isbn);
    }

    @Override
    public String toString() {
        return id + " | " + name;
    }
}