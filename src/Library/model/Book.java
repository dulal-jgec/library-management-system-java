package Library.model;

public class Book {
    private int bookId;
    private String title;
    private String authorName;
    private double price;
    private boolean issIssued;

    public Book(int bookId, String title, String authorName, double price) {
        this.bookId = bookId;
        this.title = title;
        this.authorName = authorName;
        this.price = price;
        this.issIssued = false;
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthorName() {
        return authorName;
    }

    public double getPrice() {
        return price;
    }

    public boolean issIssued() {
        return issIssued;
    }

    public void setIssIssued(boolean issued) {
        this.issIssued = issued;
    }
}
