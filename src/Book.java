public class Book extends Item {
    private final String author;
    private final int pages;

    public Book(String title, String author, int pages) {
        super(title);
        this.author = author;
        this.pages = pages;
    }

    @Override
    String displayInfo() {
        return super.getId() + ". " + getTitle() + " (Author: " + author + " / " + pages + " pages). Status: "
                + (super.isAvailable() ? "Available" : "Unavailable");
    }
}
