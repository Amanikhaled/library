package library;

public class magazine extends libraryItem {

    private final int issueNumber;

    public magazine(int catalogueId, String title, int issueNumber) {
        super(catalogueId, title, "Magazine", 0.25);
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    @Override
    public String getExtraDetail() {
        return "Issue: " + issueNumber;
    }
}
