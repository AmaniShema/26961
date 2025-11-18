package _26961.q5;

public class Instructor extends Course {
    private String instructorName;
    private String email;
    private String phone;

    public Instructor(int id, String createdDate, String updatedDate, String institutionName, String code, String address,
                      String departmentName, String departmentHead,
                      String courseName, String courseCode, int credits,
                      String instructorName, String email, String phone) {
        super(id, createdDate, updatedDate, institutionName, code, address, departmentName, departmentHead,
                courseName, courseCode, credits);
        this.instructorName = instructorName;
        setEmail(email);
        setPhone(phone);
    }

    public void setEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        if (email == null || !email.matches(emailRegex)) {
            throw new IllegalArgumentException("Validation Error: Instructor email is invalid.");
        }
        this.email = email;
    }

    public void setPhone(String phone) {
        if (phone == null || !phone.matches("\\d{10}")) {
            throw new IllegalArgumentException("Validation Error: Phone must be exactly 10 digits.");
        }
        this.phone = phone;
    }

    public String getInstructorName() {
        return instructorName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("\n--- Instructor Info ---");
        System.out.println("Name: " + instructorName);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
    }
}
