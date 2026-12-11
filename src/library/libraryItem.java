package library;

public abstract class libraryItem {

    private final int catalogueId;
    private final String title;
    private int borrowerId;
    private final String typeName;
    private final double dailyLateFee;

    libraryItem(int catalogueId, String title, String typeName, double dailyLateFee){

        if (catalogueId <= 0) {
            throw new IllegalArgumentException("Catalogue ID must be positive.");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title must not be blank.");
        }
        if (typeName == null || typeName.isBlank()) {
            throw new IllegalArgumentException("Type name must not be blank.");
        }
        if (dailyLateFee < 0) {
            throw new IllegalArgumentException("Daily late fee must not be negative.");
        }

        this.typeName = typeName;
        this.dailyLateFee = dailyLateFee;
        this.borrowerId =0;
        this.title = title;
        this.catalogueId = catalogueId;

    }

    public double getDailyLateFee() {
        return dailyLateFee;
    }

    public int getBorrowerId() {
        return borrowerId;
    }

    public int getCatalogueId() {
        return catalogueId;
    }

    public String getTitle() {
        return title;
    }

    public String getTypeName() {
        return typeName;
    }

    public boolean isAvailable(){
        return borrowerId == 0;
    }

    public boolean borrowBy(int memberId) {
        if (memberId <= 0) {
            throw new IllegalArgumentException("Member ID must be positive.");
        }
        if (!isAvailable()) {
            return false;
        }
        borrowerId = memberId;
        return true;
    }

    public boolean returnBy(int memberId) {
        if (memberId <= 0 || borrowerId != memberId) {
            return false;
        }
        borrowerId = 0;
        return true;
    }
    public double calculateLateFee(int daysLate) {
        if (daysLate < 0) {
            throw new IllegalArgumentException("Days late must not be negative.");
        }
        return dailyLateFee * daysLate;
    }

    public abstract String getExtraDetail();

    public String getSummary() {
        String status = isAvailable() ? "Available" : "Borrowed by member " + borrowerId;
        return String.format("%s | ID: %d | %s | %s | %s",
                typeName, catalogueId, title, getExtraDetail(), status);
    }


}
