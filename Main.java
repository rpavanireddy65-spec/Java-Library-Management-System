import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library library = new Library();

        // Load previous data
        library.loadData();

        int choice;

        do {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. List Overdue Books");
            System.out.println("7. Sort Books By Title");
            System.out.println("8. Sort Books By Due Date");
            System.out.println("9. Save Data");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter ISBN: ");
                    String isbn = sc.nextLine();

                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    library.addBook(
                        new Book(isbn, title, author)
                    );
                    break;

                case 2:
                    System.out.print("Enter Member ID: ");
                    String id = sc.nextLine();

                    System.out.print("Enter Member Name: ");
                    String name = sc.nextLine();

                    library.addMember(
                        new Member(id, name)
                    );
                    break;

                case 3:
                    System.out.print("Enter title or author: ");
                    library.searchBook(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Enter ISBN: ");
                    String issueIsbn = sc.nextLine();

                    System.out.print("Enter Member ID: ");
                    String issueId = sc.nextLine();

                    library.issueBook(issueIsbn, issueId);
                    break;

                case 5:
                    System.out.print("Enter ISBN: ");
                    String returnIsbn = sc.nextLine();

                    System.out.print("Enter Member ID: ");
                    String returnId = sc.nextLine();

                    library.returnBook(returnIsbn, returnId);
                    break;

                case 6:
                    library.listOverdueBooks();
                    break;

                case 7:
                    library.sortBooksByTitle();
                    break;

                case 8:
                    library.sortByDueDate();
                    break;

                case 9:
                    library.saveData();
                    break;

                case 0:
                    library.saveData();
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}