package _26961.q5;


public class ClassSession extends Student {
    private String sessionDate;
    private String topic;

    public ClassSession(int id, String createdDate, String updatedDate, String institutionName, String code, String address,
                        String departmentName, String departmentHead,
                        String courseName, String courseCode, int credits,
                        String instructorName, String email, String phone,
                        String studentName, String studentID, int age,
                        String sessionDate, String topic) {
        super(id, createdDate, updatedDate, institutionName, code, address, departmentName, departmentHead,
                courseName, courseCode, credits,
                instructorName, email, phone,
                studentName, studentID, age);

        if (sessionDate == null || sessionDate.isEmpty() || topic == null || topic.isEmpty()) {
            throw new IllegalArgumentException("Validation Error: Session date and topic cannot be empty.");
        }
        this.sessionDate = sessionDate;
        this.topic = topic;
    }

    public String getSessionDate() {
        return sessionDate;
    }

    public String getTopic() {
        return topic;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("--- Class Session Info ---");
        System.out.println("Date: " + sessionDate);
        System.out.println("Topic: " + topic);
    }
}
