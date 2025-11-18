package _26961.q3;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=================================================");
        System.out.println(" Tax Administration System: Console Input ");
        System.out.println("=================================================");

        int chainId = 4001;
        String currentDate = "2025-11-18";

        System.out.println("--- Tax Authority & Category Details ---");
        System.out.print("Authority Name: ");
        String authorityName = sc.nextLine();
        System.out.print("Region: ");
        String region = sc.nextLine();
        System.out.print("Authority Email (Valid format): ");
        String authEmail = sc.nextLine();

        System.out.print("Category Name (e.g., Income Tax): ");
        String catName = sc.nextLine();
        System.out.print("Tax Rate (as decimal, e.g., 0.15 for 15%, Must be > 0): ");
        double rate = parseDoubleSafe(sc.nextLine(), 0.01);
        System.out.print("Category Code (>= 3 chars): ");
        String catCode = sc.nextLine();

        System.out.println("--- Taxpayer Details ---");
        System.out.print("Taxpayer TIN (9 digits): ");
        String taxpayerTIN = sc.nextLine();
        System.out.print("Taxpayer Name (Not empty): ");
        String taxpayerName = sc.nextLine();
        System.out.print("Address: ");
        String address = sc.nextLine();

        System.out.println("--- Employer Details ---");
        System.out.print("Employer Name: ");
        String employerName = sc.nextLine();
        System.out.print("Employer TIN (9 digits): ");
        String employerTIN = sc.nextLine();
        System.out.print("Employer Contact Phone (10 digits): ");
        String contact = sc.nextLine();

        System.out.println("--- Employee Details ---");
        System.out.print("Employee Name: ");
        String employeeName = sc.nextLine();
        System.out.print("Gross Salary (>0): $");
        double salary = parseDoubleSafe(sc.nextLine(), 1.0);
        System.out.print("Employee TIN (9 digits): ");
        String employeeTIN = sc.nextLine();

        System.out.println("--- Declaration & Assessment Details ---");
        System.out.print("Declaration Month: ");
        String declarationMonth = sc.nextLine();
        System.out.print("Total Declared Income (>=0): $");
        double totalIncome = parseDoubleSafe(sc.nextLine(), 0.0);

        System.out.print("Assessment Date: ");
        String assessmentDate = sc.nextLine();
        System.out.print("Assessed Tax Amount (>=0): $");
        double assessedTax = parseDoubleSafe(sc.nextLine(), 0.0);

        System.out.println("--- Payment & Record Details ---");
        System.out.print("Payment Date: ");
        String paymentDate = sc.nextLine();
        System.out.print("Payment Amount (>0): $");
        double paymentAmount = parseDoubleSafe(sc.nextLine(), 1.0);

        System.out.print("Receipt Number: ");
        String receiptNo = sc.nextLine();

        double totalTaxPlaceholder = 0.0;

        try {
            System.out.println("Attempting to create Final Tax Record object...");

            TaxRecord finalRecord = new TaxRecord(
                    chainId, currentDate, currentDate,
                    authorityName, region, authEmail,
                    catName, rate, catCode,
                    taxpayerTIN, taxpayerName, address,
                    employerName, employerTIN, contact,
                    employeeName, salary, employeeTIN,
                    declarationMonth, totalIncome,
                    assessmentDate, assessedTax,
                    paymentDate, paymentAmount,
                    receiptNo, totalTaxPlaceholder
            );

            // Generate the final report
            finalRecord.displayInfo();

        } catch (IllegalArgumentException e) {
            // Catches the standard exception thrown by the validation rules
            System.err.println("FAILED TO CREATE TAX RECORD: " + e.getMessage());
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
}