package _26961.q1;

public class Purchase extends StockItem {
    private String purchaseDate;
    private int purchasedQuantity;
    private String purchaseSupplier;

    public Purchase(long id, String createdDate, String updatedDate, String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode, String supplierName, String supplierEmail, String supplierPhone,
                    String productName, double unitPrice, int stockLimit, int quantityAvailable, int reorderLevel,
                    String purchaseDate, int purchasedQuantity, String purchaseSupplier) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode, supplierName, supplierEmail, supplierPhone, productName, unitPrice, stockLimit, quantityAvailable, reorderLevel);

        if (purchasedQuantity <= 0) {
            throw new IllegalArgumentException("Purchased Quantity must be greater than 0.");
        }

        if (purchaseDate == null || purchaseDate.trim().isEmpty()) {
            throw new IllegalArgumentException("Purchase Date cannot be null or empty.");
        }

        this.purchaseDate = purchaseDate;
        this.purchasedQuantity = purchasedQuantity;
        this.purchaseSupplier = purchaseSupplier;
    }

    public String getPurchaseDate() {
        return purchaseDate;
    }

    public int getPurchasedQuantity() {
        return purchasedQuantity;
    }

    public String getPurchaseSupplier() {
        return purchaseSupplier;
    }
}
