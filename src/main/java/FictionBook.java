public class FictionBook extends Book {
    private String genre;

    public FictionBook(String title, String author, int id, String description, String genre) {
        super(title, author, id, description);
        this.genre = genre;
    }

    @Override
    public String getDescription() {
        return "Fiction Book — Title: \"" + title + "\", Author: " + author +
                ", ID: " + id + ", Genre: " + genre + ", Description: " + description;
    }
}
