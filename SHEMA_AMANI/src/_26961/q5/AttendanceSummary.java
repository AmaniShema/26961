package _26961.q5;

public final class AttendanceSummary extends LeaveRequest {
    private String reportDate;
    private int totalPresent;
    private int totalAbsent;
    private static final int TOTAL_SESSIONS = 25;

    public AttendanceSummary(int id, String createdDate, String updatedDate, String institutionName, String code, String address,
                             String departmentName, String departmentHead,
                             String courseName, String courseCode, int credits,
                             String instructorName, String email, String phone,
                             String studentName, String studentID, int age,
                             String sessionDate, String topic,
                             String recordedStudentID, String sessionID, String status,
                             String requestDate, String reason, boolean approved,
                             String reportDate, int totalPresent, int totalAbsent) {
        super(id, createdDate, updatedDate, institutionName, code, address, departmentName, departmentHead,
                courseName, courseCode, credits,
                instructorName, email, phone,
                studentName, studentID, age,
                sessionDate, topic,
                recordedStudentID, sessionID, status,
                requestDate, reason, approved);

        this.reportDate = reportDate;
        this.totalPresent = totalPresent;
        this.totalAbsent = totalAbsent;
    }

    public double generateSummary() {
        if (TOTAL_SESSIONS == 0) return 0.0;
        return ((double)totalPresent / TOTAL_SESSIONS) * 100.0;
    }

    @Override
    public void displayInfo() {
        System.out.println("26961");
        System.out.println("\n============================================");
        System.out.println("ATTENDANCE SUMMARY (FINAL CLASS)");
        System.out.println("============================================");

        super.displayInfo();

        double percentage = generateSummary();

        System.out.println("\n--- Attendance Report Summary ---");
        System.out.println("Report Date: " + reportDate);
        System.out.println("Total Sessions Tracked (for Calculation): " + TOTAL_SESSIONS);
        System.out.println("Total Present Count: " + totalPresent);
        System.out.println("Total Absent Count: " + totalAbsent);
        System.out.println("--------------------------------------------");
        System.out.println("**ATTENDANCE PERCENTAGE: " + String.format("%.2f%%", percentage) + "**");
        System.out.println("--------------------------------------------");
    }
}
