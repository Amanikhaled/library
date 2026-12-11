import library.book;
import library.dvd;
import library.libraryItem;
import library.magazine;
import Member.member;
import Member.student;
import Member.teacher;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Library lib = new Library();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> addItem();
                case "2" -> registerMember();
                case "3" -> lib.displayItems();
                case "4" -> lib.displayMembers();
                case "5" -> borrowItem();
                case "6" -> returnItem();
                case "0" -> {
                    System.out.println("Goodbye! Thank you for using the library system.");
                    running = false;
                }
                default -> System.out.println("Unknown option. Please choose 0-6.");
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("===== Bayt Al Hekma Library =====");
        System.out.println("1. Add item");
        System.out.println("2. Register member");
        System.out.println("3. Display items");
        System.out.println("4. Display members");
        System.out.println("5. Borrow item");
        System.out.println("6. Return item");
        System.out.println("0. Exit");
        System.out.print("Choose: ");
    }

    // ---------- Option 1: add item ----------

    private static void addItem() {
        System.out.println("1. Book  2. Magazine  3. DVD");
        Integer type = readInt("Type (1-3): ");
        if (type == null) return;
        if (type < 1 || type > 3) {
            System.out.println("Unknown item type. Choose 1, 2 or 3.");
            return;
        }
        Integer id = readPositiveInt("Catalogue ID: ");
        if (id == null) return;
        String title = readText("Title: ");
        if (title == null) return;

        libraryItem item = switch (type) {
            case 1 -> createBook(id, title);
            case 2 -> createMagazine(id, title);
            default -> createDvd(id, title);
        };
        if (item != null && lib.addItem(item)) {
            System.out.println("Item added: " + item.getSummary());
        }
    }

    private static libraryItem createBook(int id, String title) {
        String author = readText("Author: ");
        return author == null ? null : new book(id, title, author);
    }

    private static libraryItem createMagazine(int id, String title) {
        Integer issue = readPositiveInt("Issue number: ");
        return issue == null ? null : new magazine(id, title, issue);
    }

    private static libraryItem createDvd(int id, String title) {
        Integer minutes = readPositiveInt("Duration in minutes: ");
        return minutes == null ? null : new dvd(id, title, minutes);
    }

    // ---------- Option 2: register member ----------

    private static void registerMember() {
        System.out.println("1. Student  2. Teacher");
        Integer type = readInt("Type (1-2): ");
        if (type == null) return;
        if (type < 1 || type > 2) {
            System.out.println("Unknown member type. Choose 1 or 2.");
            return;
        }
        Integer id = readPositiveInt("Member ID: ");
        if (id == null) return;
        String name = readText("Name: ");
        if (name == null) return;

        member member = (type == 1) ? createStudent(id, name) : createTeacher(id, name);
        if (member != null && lib.registerMember(member)) {
            System.out.println("Member registered: " + member.getSummary());
        }
    }

    private static member createStudent(int id, String name) {
        Integer grade = readInt("Grade (1-12): ");
        if (grade == null) return null;
        if (grade < 1 || grade > 12) {
            System.out.println("Grade must be between 1 and 12.");
            return null;
        }
        return new student(id, name, grade);
    }

    private static member createTeacher(int id, String name) {
        String department = readText("Department: ");
        return department == null ? null : new teacher(id, name, department);
    }

    // ---------- Options 5 and 6 ----------

    private static void borrowItem() {
        Integer memberId = readInt("Member ID: ");
        if (memberId == null) return;
        Integer itemId = readInt("Item ID: ");
        if (itemId == null) return;
        if (lib.borrowItem(memberId, itemId)) {
            System.out.println("Item " + itemId + " borrowed by member " + memberId + ".");
        }
    }

    private static void returnItem() {
        Integer memberId = readInt("Member ID: ");
        if (memberId == null) return;
        Integer itemId = readInt("Item ID: ");
        if (itemId == null) return;
        Integer daysLate = readInt("Days late (whole number, 0 if on time): ");
        if (daysLate == null) return;
        double fee = lib.returnItem(memberId, itemId, daysLate);
        if (fee >= 0) {
            System.out.println("Item " + itemId + " returned by member " + memberId + ".");
            System.out.println(String.format(Locale.US, "Late fee: EGP %.2f", fee));
        }
    }

    // ---------- Input helpers (return null on invalid input) ----------

    private static String readText(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) return null;
        String text = scanner.nextLine().trim();
        if (text.isEmpty()) {
            System.out.println("This field cannot be blank. Nothing was saved.");
            return null;
        }
        return text;
    }

    private static Integer readInt(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) return null;
        String text = scanner.nextLine().trim();
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number \"" + text + "\". Please enter a whole number. Nothing was saved.");
            return null;
        }
    }

    private static Integer readPositiveInt(String prompt) {
        Integer value = readInt(prompt);
        if (value != null && value <= 0) {
            System.out.println("The number must be greater than 0. Nothing was saved.");
            return null;
        }
        return value;
    }
}
