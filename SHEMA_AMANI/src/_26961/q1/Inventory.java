package _26961.q1;

public class Inventory extends Sale {
    private int totalItems;
    private double stockValue;

    public Inventory(long id, String createdDate, String updatedDate, String warehouseName, String location, String contactNumber,
                     String categoryName, String categoryCode, String supplierName, String supplierEmail, String supplierPhone,
                     String productName, double unitPrice, int stockLimit, int quantityAvailable, int reorderLevel,
                     String purchaseDate, int purchasedQuantity, String purchaseSupplier,
                     String saleDate, int soldQuantity, String customerName,
                     int totalItems, double stockValue) {

        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit, quantityAvailable, reorderLevel, purchaseDate, purchasedQuantity, purchaseSupplier,
                saleDate, soldQuantity, customerName);

        if (totalItems < 0) {
            throw new IllegalArgumentException("Total Items cannot be negative.");
        }

        if (stockValue < 0) {
            throw new IllegalArgumentException("Stock Value cannot be negative.");
        }

        this.totalItems = totalItems;
        this.stockValue = stockValue;
    }

    public int getTotalItems() {
        return totalItems;
    }

    public double getStockValue() {
        return stockValue;
    }
}
