package _26961.q6;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=================================================");
        System.out.println("Payroll Management System: Console Input");
        System.out.println("=================================================");

        int chainId = 7001;
        String currentDate = "2025-11-18";

        System.out.println("--- Organization Details ---");
        System.out.print("Organization Name: ");
        String orgName = sc.nextLine();
        System.out.print("Org Code (>= 3 chars): ");
        String orgCode = sc.nextLine();
        System.out.print("RSSB Number (8 digits): ");
        String rssbNumber = sc.nextLine();
        System.out.print("Contact Email (Valid format): ");
        String contactEmail = sc.nextLine();

        System.out.println("--- Department Details ---");
        System.out.print("Department Name (Not empty): ");
        String deptName = sc.nextLine();
        System.out.print("Department Code (>= 3 chars): ");
        String deptCode = sc.nextLine();
        System.out.print("Manager Name (Not empty): ");
        String managerName = sc.nextLine();

        System.out.println("--- Employee Details ---");
        System.out.print("Employee ID (>= 1000): ");
        int employeeID = parseIntSafe(sc.nextLine(), 1000);
        System.out.print("Full Name: ");
        String fullName = sc.nextLine();
        System.out.print("Position: ");
        String position = sc.nextLine();
        System.out.print("Base Salary (>0): ");
        double baseSalary = parseDoubleSafe(sc.nextLine(), 50000.0);
        System.out.print("RSSB Registered (true/false): ");
        boolean rssbRegistered = parseBooleanSafe(sc.nextLine(), true);

        System.out.println("--- Payroll Period Details ---");
        System.out.print("Month (1-12): ");
        int month = parseIntSafe(sc.nextLine(), 11);
        System.out.print("Year (>= 2000): ");
        int year = parseIntSafe(sc.nextLine(), 2025);
        System.out.print("Start Date: ");
        String startDate = sc.nextLine();
        System.out.print("End Date: ");
        String endDate = sc.nextLine();

        System.out.println("--- Salary Structure Details (>= 0) ---");
        System.out.print("Basic Pay: ");
        double basicPay = parseDoubleSafe(sc.nextLine(), baseSalary);
        System.out.print("Transport Allowance: ");
        double transportAllowance = parseDoubleSafe(sc.nextLine(), 0.0);
        System.out.print("Housing Allowance: ");
        double housingAllowance = parseDoubleSafe(sc.nextLine(), 0.0);

        System.out.println("--- Deduction Details (>= 0) ---");
        // RSSB is calculated, only input PAYE and Loan
        System.out.print("PAYE Tax: ");
        double payeTax = parseDoubleSafe(sc.nextLine(), 0.0);
        System.out.print("Loan Deduction: ");
        double loanDeduction = parseDoubleSafe(sc.nextLine(), 0.0);

        System.out.println("--- Allowance Details (>= 0) ---");
        System.out.print("Overtime Hours: ");
        double overtimeHours = parseDoubleSafe(sc.nextLine(), 0.0);
        System.out.print("Overtime Rate: ");
        double overtimeRate = parseDoubleSafe(sc.nextLine(), 0.0);
        System.out.print("Bonus: ");
        double bonus = parseDoubleSafe(sc.nextLine(), 0.0);

        System.out.println("--- Payslip Details ---");
        System.out.print("Payslip Number: ");
        String payslipNumber = sc.nextLine();
        System.out.print("Issue Date: ");
        String issueDate = sc.nextLine();

        double grossSalaryPlaceholder = 0.0;
        double totalDeductionsPlaceholder = 0.0;
        double netSalaryPlaceholder = 0.0;

        try {
            System.out.println("Attempting to create Final Payslip object...");

            Payslip finalPayslip = new Payslip(
                    chainId, currentDate, currentDate,
                    orgName, orgCode, rssbNumber, contactEmail,
                    deptName, deptCode, managerName,
                    employeeID, fullName, position, baseSalary, rssbRegistered,
                    month, year, startDate, endDate,
                    basicPay, transportAllowance, housingAllowance,
                    payeTax, loanDeduction,
                    overtimeHours, overtimeRate, bonus,
                    grossSalaryPlaceholder, totalDeductionsPlaceholder, netSalaryPlaceholder,
                    payslipNumber, issueDate
            );
            finalPayslip.generatePayslip();

        } catch (IllegalArgumentException e) {
            System.err.println(" FAILED TO GENERATE PAYSLIP: " + e.getMessage());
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

    private static double parseDoubleSafe(String s, double fallback) {
        try {
            return Double.parseDouble(s.trim());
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
}
