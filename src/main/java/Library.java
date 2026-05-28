import java.util.ArrayList;
import java.util.List;


public class Library {
    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.getTitle());
    }

    public void removeBookById(int id) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == id) {
                books.remove(i);
                System.out.println("Book removed with ID: " + id);
                return;
            }
        }
        System.out.println("Book not found.");
    }

    public void listAllBooks() {
        System.out.println("\nLibrary Collection:");
        for (Book book : books) {
            System.out.println(book.getDescription());
        }
    }

    public void searchByAuthor(String author) {
        System.out.println("\nBooks by " + author + ":");

        boolean found = false;
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                System.out.println(book.getDescription());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found.");
        }
    }
}
