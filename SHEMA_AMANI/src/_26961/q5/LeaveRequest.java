package _26961.q5;


public class LeaveRequest extends AttendanceRecord {
    private String requestDate;
    private String reason;
    private boolean approved;

    public LeaveRequest(int id, String createdDate, String updatedDate, String institutionName, String code, String address,
                        String departmentName, String departmentHead,
                        String courseName, String courseCode, int credits,
                        String instructorName, String email, String phone,
                        String studentName, String studentID, int age,
                        String sessionDate, String topic,
                        String recordedStudentID, String sessionID, String status,
                        String requestDate, String reason, boolean approved) {
        super(id, createdDate, updatedDate, institutionName, code, address, departmentName, departmentHead,
                courseName, courseCode, credits,
                instructorName, email, phone,
                studentName, studentID, age,
                sessionDate, topic,
                recordedStudentID, sessionID, status);

        this.requestDate = requestDate;
        setReason(reason);
        setApproved(approved);
    }

    public void setReason(String reason) {
        if (reason == null || reason.trim().isEmpty()) {
            throw new IllegalArgumentException("Validation Error: Leave reason cannot be empty.");
        }
        this.reason = reason;
    }

    public void setApproved(boolean approved) {
        this.approved = approved;
    }

    public String getRequestDate() {
        return requestDate;
    }

    public String getReason() {
        return reason;
    }

    public boolean isApproved() {
        return approved;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("\n--- Leave Request Info ---");
        System.out.println("Request Date: " + requestDate);
        System.out.println("Reason: " + reason);
        System.out.println("Approved: " + (approved ? "YES" : "NO"));
    }
}
