public abstract class Book {
    protected String title;
    protected String author;
    protected int id;
    protected String description;

    public Book(String title, String author, int id, String description) {
        this.title = title;
        this.author = author;
        this.id = id;
        this.description = description;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getId() {
        return id;
    }

    public String getDescriptionText() {
        return description;
    }

    public abstract String getDescription();
}
