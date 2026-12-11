import Member.member;
import library.libraryItem;

import java.lang.reflect.Member;

public class Library {

    private final int CAPACITY =10;

    private final libraryItem[] items = new libraryItem[CAPACITY];
    private int itemCount=0;

    private final member[] members = new member[CAPACITY];
    private int memberCount=0;


    public boolean addItem(libraryItem item){
        if (item == null){
            System.out.println("Cannot add item: no item was given.");
            return false;
        }
        if (item.getCatalogueId() <= 0){
            System.out.println("Cannot add item: catalogue ID must be positive.");
            return false;
        }
        if (itemCount> CAPACITY){
            System.out.println("Cannot add item: the catalogue is full (" + CAPACITY + " items).");
            return false;
        }
        items[itemCount++] = item;
        return true;

    }

    public boolean registerMember(member member){
        if (member == null){
            System.out.println("Cannot add item: no item was given.");
            return false;
        }
        if (member.getMembershipId() <= 0){
            System.out.println("Cannot add item: catalogue ID must be positive.");
            return false;
        }
        if (itemCount> CAPACITY){
            System.out.println("Cannot add item: the catalogue is full (" + CAPACITY + " items).");
            return false;
        }

        members[memberCount++] = member;
        return true;

    }

    public libraryItem findItem(int id){
        for(int i =0; i< items.length; i++){
            if(items[i].getCatalogueId() == id){
                return items[i];
            }
        }
        return null;
    }

    public member findMember(int id){
        for(int i =0; i< members.length; i++){
            if(members[i].getMembershipId() == id){
                return members[i];
            }
        }

        return null;
    }

    public boolean borrowItem(int memberId ,int itemId){
        member member = findMember(memberId);

        if (member == null) {
            System.out.println("Cannot borrow: member " + memberId + " does not exist.");
            return false;
        }

        libraryItem item = findItem(itemId);

        if (item == null) {
            System.out.println("Cannot borrow: item " + itemId + " does not exist.");
            return false;
        }

        if (!item.isAvailable()) {
            System.out.println("Cannot borrow: item " + itemId + " is already borrowed.");
            return false;
        }

        if (!member.canBorrow()) {
            System.out.println("Cannot borrow: " + member.getName() + " has reached the limit of "
                    + member.getBorrowingLimit() + " items.");
            return false;
        }

        if (!item.borrowBy(memberId)) {
            System.out.println("Cannot borrow: the item could not be borrowed.");
            return false;
        }
        member.addBorrow();
        return true;

    }

    public double returnItem(int memberId, int itemId, int daysLate) {
        member member = findMember(memberId);
        if (member == null) {
            System.out.println("Cannot return: member " + memberId + " does not exist.");
            return -1;
        }
        libraryItem item = findItem(itemId);
        if (item == null) {
            System.out.println("Cannot return: item " + itemId + " does not exist.");
            return -1;
        }
        if (daysLate < 0) {
            System.out.println("Cannot return: late days cannot be negative.");
            return -1;
        }

        if (item.isAvailable()) {
            System.out.println("Cannot return: item " + itemId + " is not currently borrowed.");
            return -1;
        }

        if (item.getBorrowerId() != memberId) {
            System.out.println("Cannot return: item " + itemId + " is not held by member " + memberId + ".");
            return -1;
        }

        double fee = item.calculateLateFee(daysLate);

        if (!item.returnBy(memberId)) {
            System.out.println("Cannot return: the item could not be returned.");
            return -1;
        }
        member.removeBorrowed();
        return fee;
    }

    public void displayItems() {
        if (itemCount == 0) {
            System.out.println("No items in the catalogue yet.");
            return;
        }
        for (int i = 0; i < itemCount; i++) {
            System.out.println(items[i].getSummary());
        }
    }

    public void displayMembers() {
        if (memberCount == 0) {
            System.out.println("No members registered yet.");
            return;
        }
        for (int i = 0; i < memberCount; i++) {
            System.out.println(members[i].getSummary());
        }
    }



}
