public class ReferenceBook extends Book {
    private int edition;

    public ReferenceBook(String title, String author, int id, String description, int edition) {
        super(title, author, id, description);
        this.edition = edition;
    }

    @Override
    public String getDescription() {
        return "Reference Book — Title: \"" + title + "\", Author: " + author +
                ", ID: " + id + ", Edition: " + edition +
                ", Description: " + description;
    }
}
