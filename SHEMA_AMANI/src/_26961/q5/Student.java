package _26961.q5;


public class Student extends Instructor {
    private String studentName;
    private String studentID;
    private int age;

    public Student(int id, String createdDate, String updatedDate, String institutionName, String code, String address,
                   String departmentName, String departmentHead,
                   String courseName, String courseCode, int credits,
                   String instructorName, String email, String phone,
                   String studentName, String studentID, int age) {
        super(id, createdDate, updatedDate, institutionName, code, address, departmentName, departmentHead,
                courseName, courseCode, credits,
                instructorName, email, phone);
        this.studentName = studentName;
        this.studentID = studentID;
        setAge(age);
    }

    public void setAge(int age) {
        if (age <= 0) {
            throw new IllegalArgumentException("Validation Error: Age must be greater than 0.");
        }
        this.age = age;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getStudentID() {
        return studentID;
    }

    public int getAge() {
        return age;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("\n--- Student Info ---");
        System.out.println("Name: " + studentName);
        System.out.println("ID: " + studentID);
        System.out.println("Age: " + age);
    }
}
