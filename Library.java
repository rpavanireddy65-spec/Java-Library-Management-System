import java.util.*;
import java.time.LocalDate;
import java.io.*;

public class Library {

    private HashMap<String, Book> books = new HashMap<>();
    private ArrayList<Member> members = new ArrayList<>();

    private static final String FILE = "library_data.txt";

    // Add book
    public void addBook(Book book) {
        if (books.containsKey(book.getIsbn())) {
            System.out.println("Book already exists!");
            return;
        }

        books.put(book.getIsbn(), book);
        System.out.println("Book added successfully!");
    }

    // Add member
    public void addMember(Member member) {
        for (Member m : members) {
            if (m.getId().equals(member.getId())) {
                System.out.println("Member already exists!");
                return;
            }
        }

        members.add(member);
        System.out.println("Member added successfully!");
    }

    // Search by title or author (case-insensitive)
    public void searchBook(String keyword) {
        boolean found = false;

        for (Book b : books.values()) {
            if (b.getTitle().toLowerCase().contains(keyword.toLowerCase())
                || b.getAuthor().toLowerCase().contains(keyword.toLowerCase())) {

                System.out.println(b);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found!");
        }
    }

    // Issue book
    public void issueBook(String isbn, String memberId) {
        Book book = books.get(isbn);
        Member member = findMember(memberId);

        if (book == null || member == null) {
            System.out.println("Invalid book or member!");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Book is already issued!");
            return;
        }

        book.setAvailable(false);
        member.borrowBook(isbn, LocalDate.now());

        System.out.println("Book issued successfully!");
        System.out.println("Due Date: " +
            LocalDate.now().plusDays(14));
    }

    // Return book
    public void returnBook(String isbn, String memberId) {
        Book book = books.get(isbn);
        Member member = findMember(memberId);

        if (book == null || member == null ||
            !member.hasBorrowed(isbn)) {

            System.out.println("Invalid return details!");
            return;
        }

        member.returnBook(isbn);
        book.setAvailable(true);

        System.out.println("Book returned successfully!");
    }

    // Find member
    private Member findMember(String id) {
        for (Member m : members) {
            if (m.getId().equals(id)) {
                return m;
            }
        }
        return null;
    }

    // List overdue books
    public void listOverdueBooks() {
        LocalDate today = LocalDate.now();
        boolean found = false;

        System.out.println("\n--- Overdue Books ---");

        for (Member m : members) {
            for (Map.Entry<String, LocalDate> entry :
                 m.getBorrowedBooks().entrySet()) {

                LocalDate dueDate =
                    entry.getValue().plusDays(14);

                if (today.isAfter(dueDate)) {
                    Book b = books.get(entry.getKey());

                    System.out.println(
                        "Book: " + b.getTitle() +
                        " | Member: " + m.getName() +
                        " | Due Date: " + dueDate
                    );

                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No overdue books!");
        }
    }

    // Sort books by title
    public void sortBooksByTitle() {
        ArrayList<Book> list =
            new ArrayList<>(books.values());

        list.sort(Comparator.comparing(
            Book::getTitle,
            String.CASE_INSENSITIVE_ORDER
        ));

        System.out.println("\n--- Books Sorted By Title ---");

        for (Book b : list) {
            System.out.println(b);
        }
    }

    // Sort borrowed books by due date
    public void sortByDueDate() {
        ArrayList<String> list = new ArrayList<>();

        for (Member m : members) {
            for (Map.Entry<String, LocalDate> entry :
                 m.getBorrowedBooks().entrySet()) {

                LocalDate dueDate =
                    entry.getValue().plusDays(14);

                list.add(
                    books.get(entry.getKey()).getTitle()
                    + " | Member: " + m.getName()
                    + " | Due: " + dueDate
                );
            }
        }

        // Sort using due date
        list.sort(Comparator.comparing(
            s -> LocalDate.parse(
                s.substring(s.lastIndexOf("Due: ") + 5)
            )
        ));

        System.out.println("\n--- Sorted By Due Date ---");

        for (String s : list) {
            System.out.println(s);
        }
    }

    // Save data to file
    public void saveData() {
        try (PrintWriter writer =
             new PrintWriter(new FileWriter(FILE))) {

            for (Book b : books.values()) {
                writer.println(
                    "BOOK," + b.getIsbn() + "," +
                    b.getTitle() + "," + b.getAuthor()
                    + "," + b.isAvailable()
                );
            }

            for (Member m : members) {
                writer.println(
                    "MEMBER," + m.getId() + "," + m.getName()
                );

                for (Map.Entry<String, LocalDate> entry :
                     m.getBorrowedBooks().entrySet()) {

                    writer.println(
                        "BORROW," + m.getId() + "," +
                        entry.getKey() + "," + entry.getValue()
                    );
                }
            }

            System.out.println("Data saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // Load data from file
    public void loadData() {
        File file = new File(FILE);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader =
             new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",", -1);

                switch (data[0]) {

                    case "BOOK":
                        Book book = new Book(
                            data[1], data[2], data[3]
                        );

                        book.setAvailable(
                            Boolean.parseBoolean(data[4])
                        );

                        books.put(data[1], book);
                        break;

                    case "MEMBER":
                        members.add(
                            new Member(data[1], data[2])
                        );
                        break;

                    case "BORROW":
                        Member member = findMember(data[1]);

                        if (member != null) {
                            member.borrowBook(
                                data[2],
                                LocalDate.parse(data[3])
                            );
                        }
                        break;
                }
            }

            System.out.println("Data loaded successfully!");

        } catch (IOException | RuntimeException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}