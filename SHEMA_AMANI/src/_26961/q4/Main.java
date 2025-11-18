package _26961.q4;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=================================================");
        System.out.println(" Procurement Management System: Console Input");
        System.out.println("=================================================");

        int chainId = 5001;
        String currentDate = "2025-11-18";


        System.out.println("--- Organization & Department Details ---");
        System.out.print("Organization Name: ");
        String orgName = sc.nextLine();
        System.out.print("Address: ");
        String address = sc.nextLine();
        System.out.print("Contact Email (Valid format): ");
        String contactEmail = sc.nextLine();

        System.out.print("Department Name: ");
        String deptName = sc.nextLine();
        System.out.print("Department Code (Alphanumeric, >= 3 chars): ");
        String deptCode = sc.nextLine();

        System.out.println("--- Supplier & Product Details ---");
        System.out.print("Supplier Name: ");
        String supplierName = sc.nextLine();
        System.out.print("Supplier TIN (9 digits): ");
        String supplierTIN = sc.nextLine();
        System.out.print("Supplier Contact Phone (10 digits): ");
        String contact = sc.nextLine();

        System.out.print("Product Name: ");
        String productName = sc.nextLine();
        System.out.print("Unit Price (>0): $");
        double unitPrice = parseDoubleSafe(sc.nextLine(), 1.0);
        System.out.print("Quantity (>=0): ");
        int quantity = parseIntSafe(sc.nextLine(), 1);

        System.out.println("--- Purchase Order Details ---");
        System.out.print("PO Number: ");
        String poNumber = sc.nextLine();
        System.out.print("Order Date: ");
        String orderDate = sc.nextLine();
        System.out.print("Total Amount (PO Estimate, >0): ");
        double totalAmount = parseDoubleSafe(sc.nextLine(), unitPrice * quantity);

        System.out.println("--- Delivery & Inspection Details ---");
        System.out.print("Delivery Date: ");
        String deliveryDate = sc.nextLine();
        System.out.print("Delivered By Name: ");
        String deliveredBy = sc.nextLine();

        System.out.print("Inspector Name: ");
        String inspectorName = sc.nextLine();
        System.out.print("Inspection Status (Passed/Failed): ");
        String status = sc.nextLine();
        System.out.print("Inspection Remarks: ");
        String remarks = sc.nextLine();

        System.out.println("--- Invoice & Report Details ---");
        System.out.print("Invoice Number: ");
        String invoiceNo = sc.nextLine();
        System.out.print("Invoice Amount (>0): $");
        double invoiceAmount = parseDoubleSafe(sc.nextLine(), totalAmount); // Default to PO total

        System.out.print("Report Date: ");
        String reportDate = sc.nextLine();
        System.out.print("Report Summary: ");
        String summary = sc.nextLine();


        try {
            System.out.println("Attempting to create Final Procurement Report object...");

            ProcurementReport finalReport = new ProcurementReport(
                    chainId, currentDate, currentDate,
                    orgName, address, contactEmail,
                    deptName, deptCode,
                    supplierName, supplierTIN, contact,
                    productName, unitPrice, quantity,
                    poNumber, orderDate, totalAmount,
                    deliveryDate, deliveredBy,
                    inspectorName, status, remarks,
                    invoiceNo, invoiceAmount,
                    reportDate, summary
            );

            finalReport.displayInfo();

        } catch (IllegalArgumentException e) {
            System.err.println("FAILED TO CREATE PROCUREMENT REPORT: " + e.getMessage());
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
