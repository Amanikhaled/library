package library;

public class book extends libraryItem {

   private String author;

    public book(int catalogueId, String title, String author) {
        super(catalogueId, title, "Book", 0.50);
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Author must not be blank.");
        }
        this.author = author.trim();
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public String getExtraDetail() {
        return "Author" + author;
    }
}
