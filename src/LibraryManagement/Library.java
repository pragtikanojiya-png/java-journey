package LibraryManagement;
import java.util.ArrayList;
import java.util.HashMap;
public class Library {
    private ArrayList<Book> books;
    private ArrayList<Member> members;
    private HashMap<Book, Member> issuedBooks;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
        issuedBooks = new HashMap<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void addMember(Member member) {
        members.add(member);
    }

    public void displayBook() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
        }
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public void displayMembers() {
        if (members.isEmpty()) {
            System.out.println("no Members availabel");
        }
        for (Member member : members) {
            System.out.println(member);
        }
    }

    public void issueBook(int bookId, int memberId) {

        Book foundBook = null;
        Member foundMember = null;

        // Step 1: Find the book
        for (Book book : books) {
            if (book.getId() == bookId) {
                foundBook = book;
                break;
            }
        }
        if (foundBook == null) {
            System.out.println("Book not found.");
            return;
        }
        if (issuedBooks.containsKey(foundBook)) {
            System.out.println("Book is already issued.");
            return;
        }
        for (Member member : members) {
            if (member.getId() == memberId) {
                foundMember = member;
                break;
            }
        }
        if (foundMember == null) {
            System.out.println("Member not found.");
            return;
        }
        issuedBooks.put(foundBook, foundMember);

        System.out.println("Book issued successfully to " + foundMember.getName());
    }
    public void returnBook(int bookId) {

        Book foundBook = null;

        // Step 1: Find the book
        for (Book book : books) {
            if (book.getId() == bookId) {
                foundBook = book;
                break;
            }
        }

        // Step 2: Check whether book exists
        if (foundBook == null) {
            System.out.println("Book not found.");
            return;
        }

        // Step 3: Check whether book was issued
        if (issuedBooks.containsKey(foundBook)) {

            // Step 4: Remove book from issuedBooks
            issuedBooks.remove(foundBook);

            System.out.println("Book returned successfully.");

        } else {
            System.out.println("This book was not issued.");
        }
    }
    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book book : books) {

            System.out.print(book);

            if (issuedBooks.containsKey(book)) {
                System.out.println(" | Status: Issued");
            } else {
                System.out.println(" | Status: Available");
            }
        }
    }
}