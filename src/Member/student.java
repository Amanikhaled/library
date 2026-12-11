package Member;

public class student extends member{

    private final int grade;

    public student(int memberId, String name, int grade) {
        super(memberId, name, "Student", 3);

        if (grade < 1 || grade > 12) {
            throw new IllegalArgumentException("Grade must be between 1 and 12.");
        }

        this.grade = grade;
    }

    public int getGrade() {
        return grade;
    }

    @Override
    public String getExtraDetail() {
        return "Grade: " + grade;
    }
}
