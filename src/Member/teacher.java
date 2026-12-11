package Member;

public class teacher extends member {

    private final String department;

    public teacher(int memberId, String name, String department) {
        super(memberId, name,"Teacher", 5);

        if (department == null || department.isBlank()) {
            throw new IllegalArgumentException("Department must not be blank.");
        }

        this.department = department.trim();
    }

    public String getDepartment() {
        return department;
    }

    public String getExtraDetail() {
        return "Department: " + department;
    }
}
