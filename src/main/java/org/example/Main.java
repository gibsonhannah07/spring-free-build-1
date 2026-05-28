public class Main {
    public static void main(String[] args) {

        Library library = new Library();

        FictionBook score = new FictionBook(
                "Score",
                "Kennedy Ryan",
                2026,
                "A script writer falls in love with the pianist on a film.",
                "Romance"
        );

        FictionBook longShot = new FictionBook(
                "Long Shot",
                "Kennedy Ryan",
                1234,
                "A love triangle between two basketball stars.",
                "Romance"
        );

        FictionBook murderCake = new FictionBook(
                "Murder is a Piece of Cake",
                "Valerie Burns",
                90810,
                "A murder happens at the local mystery store.",
                "Mystery"
        );

        ReferenceBook storytelling = new ReferenceBook(
                "Storytelling for Grantseekers",
                "Clarke",
                90210,
                "How to write to receive grants.",
                1
        );

        ReferenceBook dsm = new ReferenceBook(
                "DSM-5",
                "APA",
                15214,
                "How to categorize and diagnose.",
                5
        );

        // add all books to the library
        library.addBook(score);
        library.addBook(longShot);
        library.addBook(murderCake);
        library.addBook(storytelling);
        library.addBook(dsm);

        library.listAllBooks();

        library.searchByAuthor("Kennedy Ryan");

        library.removeBookById(1234);

        library.listAllBooks(); //after removal
    }
}
