package _26961.q1;

public class StockReport extends Inventory {
    private String reportDate;
    private String remarks;

    public StockReport(long id, String createdDate, String updatedDate, String warehouseName, String location, String contactNumber,
                       String categoryName, String categoryCode, String supplierName, String supplierEmail, String supplierPhone,
                       String productName, double unitPrice, int stockLimit, int quantityAvailable, int reorderLevel,
                       String purchaseDate, int purchasedQuantity, String purchaseSupplier,
                       String saleDate, int soldQuantity, String customerName,
                       int totalItems, double stockValue,
                       String reportDate, String remarks) {

        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit, quantityAvailable, reorderLevel, purchaseDate, purchasedQuantity, purchaseSupplier,
                saleDate, soldQuantity, customerName, totalItems, stockValue);

        if (reportDate == null || reportDate.trim().isEmpty()) {
            throw new IllegalArgumentException("Report Date cannot be null or empty.");
        }

        if (remarks == null || remarks.trim().isEmpty()) {
            throw new IllegalArgumentException("Remarks cannot be empty.");
        }

        this.reportDate = reportDate;
        this.remarks = remarks;
    }

    public String getReportDate() {
        return reportDate;
    }

    public String getRemarks() {
        return remarks;
    }

    public void generateReport() {
        System.out.println("26961");
        System.out.println("===================================");
        System.out.println("           STOCK REPORT ");
        System.out.println("==================================");
        System.out.println("Report Date: " + getReportDate());
        System.out.println("Remarks    : " + getRemarks());
        System.out.println();

        System.out.println("--- Core Product Information ---");
        System.out.println("Warehouse  : " + getWarehouseName() + " (" + getLocation() + ")");
        System.out.println("Category   : " + getCategoryName() + " [" + getCategoryCode() + "]");
        System.out.println("Supplier   : " + getSupplierName() + " | " + getSupplierPhone());
        System.out.println("Product    : " + getProductName() + " | Price: $" + String.format("%.2f", getUnitPrice()));
        System.out.println();

        System.out.println("--- Stock and Transactions ---");
        System.out.println("Stock Info : Available=" + getQuantityAvailable() + ", Reorder Level=" + getReorderLevel() + ", Stock Limit=" + getStockLimit());
        System.out.println("Last Purchase: " + getPurchaseDate() + " | Qty: " + getPurchasedQuantity());
        System.out.println("Last Sale    : " + getSaleDate() + " | Qty: " + getSoldQuantity() + " | Customer: " + getCustomerName());
        System.out.println();

        System.out.println("--- Summary ---");
        System.out.println("INVENTORY  : Total Items=" + getTotalItems() + " | Stock Value=$" + String.format("%.2f", getStockValue()));
        System.out.println("==================================");
    }

}
