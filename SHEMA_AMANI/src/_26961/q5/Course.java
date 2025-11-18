package _26961.q5;


public class Course extends Department {
    private String courseName;
    private String courseCode;
    private int credits;

    public Course(int id, String createdDate, String updatedDate, String institutionName, String code, String address,
                  String departmentName, String departmentHead,
                  String courseName, String courseCode, int credits) {
        super(id, createdDate, updatedDate, institutionName, code, address, departmentName, departmentHead);
        this.courseName = courseName;
        this.courseCode = courseCode;
        setCredits(credits); // Validation via setter
    }

    public void setCredits(int credits) {
        if (credits <= 0) {
            throw new IllegalArgumentException("Validation Error: Course credits must be greater than 0.");
        }
        this.credits = credits;
    }

    public int getCredits() {
        return credits;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("\n--- Course Info ---");
        System.out.println("Name: " + courseName);
        System.out.println("Code: " + courseCode);
        System.out.println("Credits: " + credits);
    }
}
