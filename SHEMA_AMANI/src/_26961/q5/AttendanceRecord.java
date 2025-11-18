package _26961.q5;


public class AttendanceRecord extends ClassSession {
    private String recordedStudentID;
    private String sessionID;
    private String status;

    public AttendanceRecord(int id, String createdDate, String updatedDate, String institutionName, String code, String address,
                            String departmentName, String departmentHead,
                            String courseName, String courseCode, int credits,
                            String instructorName, String email, String phone,
                            String studentName, String studentID, int age,
                            String sessionDate, String topic,
                            String recordedStudentID, String sessionID, String status) {
        super(id, createdDate, updatedDate, institutionName, code, address, departmentName, departmentHead,
                courseName, courseCode, credits,
                instructorName, email, phone,
                studentName, studentID, age,
                sessionDate, topic);

        this.recordedStudentID = recordedStudentID;
        this.sessionID = sessionID;
        setStatus(status);
    }

    public void setStatus(String status) {
        String normalizedStatus = status != null ? status.trim().toLowerCase() : "";
        if (normalizedStatus.equals("present") || normalizedStatus.equals("absent")) {
            this.status = status;
        } else {
            throw new IllegalArgumentException("Validation Error: Status must be 'Present' or 'Absent'.");
        }
    }

    public String getRecordedStudentID() {
        return recordedStudentID;
    }

    public String getSessionID() {
        return sessionID;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("--- Attendance Record Info ---");
        System.out.println("Student ID (Recorded): " + recordedStudentID);
        System.out.println("Session ID: " + sessionID);
        System.out.println("Status: " + status);
    }
}
