package _26961.q5;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=================================================");
        System.out.println(" Attendance Management System: Console Input ");
        System.out.println("=================================================");

        int chainId = 6001;
        String currentDate = "2025-11-18";

        System.out.println("--- Institution & Department Details ---");
        System.out.print("Institution Name: ");
        String institutionName = sc.nextLine();
        System.out.print("Institution Code (>= 3 chars): ");
        String code = sc.nextLine();
        System.out.print("Address: ");
        String address = sc.nextLine();

        System.out.print("Department Name (Not empty): ");
        String departmentName = sc.nextLine();
        System.out.print("Department Head (Not empty): ");
        String departmentHead = sc.nextLine();

        System.out.println("--- Course Details ---");
        System.out.print("Course Name: ");
        String courseName = sc.nextLine();
        System.out.print("Course Code: ");
        String courseCode = sc.nextLine();
        System.out.print("Credits (>0): ");
        int credits = parseIntSafe(sc.nextLine(), 1);

        System.out.println("--- Instructor & Student Details ---");
        System.out.print("Instructor Name: ");
        String instructorName = sc.nextLine();
        System.out.print("Instructor Email (Valid format): ");
        String email = sc.nextLine();
        System.out.print("Instructor Phone (10 digits): ");
        String phone = sc.nextLine();

        System.out.print("Student Name: ");
        String studentName = sc.nextLine();
        System.out.print("Student ID: ");
        String studentID = sc.nextLine();
        System.out.print("Age (>0): ");
        int age = parseIntSafe(sc.nextLine(), 1);

        System.out.println("--- Session & Attendance Details ---");
        System.out.print("Session Date (Not empty): ");
        String sessionDate = sc.nextLine();
        System.out.print("Topic (Not empty): ");
        String topic = sc.nextLine();

        System.out.print("Recorded Student ID (for attendance): ");
        String recordedStudentID = sc.nextLine();
        System.out.print("Session ID (for attendance): ");
        String sessionID = sc.nextLine();
        System.out.print("Attendance Status (Present/Absent): ");
        String status = sc.nextLine();

        System.out.println("--- Leave Request Details ---");
        System.out.print("Request Date: ");
        String requestDate = sc.nextLine();
        System.out.print("Reason (Not empty): ");
        String reason = sc.nextLine();
        System.out.print("Approved (true/false): ");
        boolean approved = parseBooleanSafe(sc.nextLine(), false);

        System.out.println("--- Final Summary Details ---");
        System.out.print("Report Date: ");
        String reportDate = sc.nextLine();
        System.out.print("Total Sessions Present (for calculation): ");
        int totalPresent = parseIntSafe(sc.nextLine(), 1);
        System.out.print("Total Sessions Absent (for calculation): ");
        int totalAbsent = parseIntSafe(sc.nextLine(), 0);

        // --- 3. Object Creation and Report Generation ---

        try {
            System.out.println("Attempting to create Final Attendance Summary object...");

            AttendanceSummary finalSummary = new AttendanceSummary(
                    chainId, currentDate, currentDate,
                    institutionName, code, address,
                    departmentName, departmentHead,
                    courseName, courseCode, credits,
                    instructorName, email, phone,
                    studentName, studentID, age,
                    sessionDate, topic,
                    recordedStudentID, sessionID, status,
                    requestDate, reason, approved,
                    reportDate, totalPresent, totalAbsent
            );

            // Generate the final report
            finalSummary.displayInfo();

        } catch (IllegalArgumentException e) {
            System.err.println("FAILED TO CREATE ATTENDANCE SUMMARY: " + e.getMessage());
            System.err.println("Please correct the invalid data and try again.");
        } finally {
            sc.close();
        }
    }


    private static int parseIntSafe(String s, int fallback) {
        try {
            return Integer.parseInt(s.trim());
        } catch (Exception e) {
            return fallback;
        }
    }

    private static boolean parseBooleanSafe(String s, boolean fallback) {
        try {
            String trimmed = s.trim().toLowerCase();
            if (trimmed.equals("true") || trimmed.equals("t") || trimmed.equals("yes") || trimmed.equals("y")) {
                return true;
            } else if (trimmed.equals("false") || trimmed.equals("f") || trimmed.equals("no") || trimmed.equals("n")) {
                return false;
            }
            return fallback;
        } catch (Exception e) {
            return fallback;
        }
    }

    private static double parseDoubleSafe(String s, double fallback) {
        try {
            return Double.parseDouble(s.trim());
        } catch (Exception e) {
            return fallback;
        }
    }
}
