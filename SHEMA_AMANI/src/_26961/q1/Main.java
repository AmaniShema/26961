package _26961.q1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);

                System.out.print("Warehouse name: ");
                String wName = sc.nextLine();

                System.out.print("Location: ");
                String wLoc = sc.nextLine();

                System.out.print("Contact (10 digits): ");
                String wPhone = sc.nextLine();

                System.out.print("Category name: ");
                String catName = sc.nextLine();

                System.out.print("Category code (>=3 chars): ");
                String catCode = sc.nextLine();

                System.out.print("Supplier name: ");
                String supName = sc.nextLine();

                System.out.print("Supplier email: ");
                String supEmail = sc.nextLine();

                System.out.print("Supplier phone (10 digits): ");
                String supPhone = sc.nextLine();

                System.out.print("Product name: ");
                String prodName = sc.nextLine();

                System.out.print("Unit price (>0): ");
                double unitPrice = parseDoubleSafe(sc.nextLine(), 1.0);

                System.out.print("Stock limit (>=0): ");
                int stockLimit = parseIntSafe(sc.nextLine(), 0);

                System.out.print("Quantity available (>=0): ");
                int qtyAvailable = parseIntSafe(sc.nextLine(), 0);

                System.out.print("Reorder level (>=0): ");
                int reorder = parseIntSafe(sc.nextLine(), 0);

                System.out.print("Purchase date: ");
                String purchaseDate = sc.nextLine();

                System.out.print("Purchased quantity (>0): ");
                int purchasedQty = parseIntSafe(sc.nextLine(), 1);

                System.out.print("Purchase supplier: ");
                String purchaseSupplier = sc.nextLine();

                System.out.print("Sale date: ");
                String saleDate = sc.nextLine();

                System.out.print("Sold quantity (>0): ");
                int soldQty = parseIntSafe(sc.nextLine(), 1);

                System.out.print("Customer name: ");
                String customerName = sc.nextLine();

                int totalItems = Math.max(0, qtyAvailable - soldQty + purchasedQty);
                double stockValue = Math.max(0, totalItems * unitPrice);
                StockReport report = new StockReport(
                        1, "2025-11-18", "2025-11-18",
                        wName, wLoc, wPhone,
                        catName, catCode,
                        supName, supEmail, supPhone,
                        prodName, unitPrice, stockLimit,
                        qtyAvailable, reorder,
                        purchaseDate, purchasedQty, purchaseSupplier,
                        saleDate, soldQty, customerName,
                        totalItems, stockValue,
                        "2025-11-18", "Auto-generated report"
                );

                report.generateReport();
                sc.close();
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
