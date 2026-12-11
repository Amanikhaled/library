package Member;

public abstract class member {

    private final int memberId;
    private final String name;
    private final String typeName;
    private final int borrowLimit;
    private int borrowedCount;

    public member(int memberId,String name,String typeName,int borrowLimit){

        if (memberId <= 0) {
            throw new IllegalArgumentException("Membership ID must be positive.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be blank.");
        }
        if (typeName == null || typeName.isBlank()) {
            throw new IllegalArgumentException("Type name must not be blank.");
        }
        if (borrowLimit <= 0) {
            throw new IllegalArgumentException("Borrowing limit must be positive.");
        }

        this.borrowLimit= borrowLimit;
        this.memberId = memberId;
        this.name= name;
        this.typeName = typeName;
        this.borrowedCount =0;

    }

    public String getTypeName() {
        return typeName;
    }

    public double getBorrowingLimit() {
        return borrowLimit;
    }

    public int getMembershipId() {
        return memberId;
    }

    public int getNumberOfItems() {
        return borrowedCount;
    }

    public String getName() {
        return name;
    }

    public boolean canBorrow(){
        return borrowedCount < borrowLimit;
    }

    public void addBorrow(){
        borrowedCount++;
    }

    public void removeBorrowed(){
        if (borrowedCount >= 0){
            borrowedCount--;
        }

    }

    public abstract String getExtraDetail();

    public String getSummary() {
        return String.format("%s | ID: %d | %s | %s | Held: %d/%d",
                typeName, memberId, name, getExtraDetail(), borrowedCount, borrowLimit);
    }
}
