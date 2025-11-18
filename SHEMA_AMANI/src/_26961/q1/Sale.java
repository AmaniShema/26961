package _26961.q1;

public class Sale extends Purchase {
    private String saleDate;
    private int soldQuantity;
    private String customerName;

    public Sale(long id, String createdDate, String updatedDate, String warehouseName, String location, String contactNumber,
                String categoryName, String categoryCode, String supplierName, String supplierEmail, String supplierPhone,
                String productName, double unitPrice, int stockLimit, int quantityAvailable, int reorderLevel,
                String purchaseDate, int purchasedQuantity, String purchaseSupplier,
                String saleDate, int soldQuantity, String customerName) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode, supplierName, supplierEmail, supplierPhone, productName, unitPrice, stockLimit, quantityAvailable, reorderLevel, purchaseDate, purchasedQuantity, purchaseSupplier);

        if (saleDate == null || saleDate.trim().isEmpty()){
            throw new IllegalArgumentException("Sale Date cannot be empty.");
        }

        if (soldQuantity <= 0){ // Corrected to be strictly greater than 0
            throw new IllegalArgumentException("Sold Quantity must be greater than 0.");
        }

        if (customerName == null || customerName.trim().isEmpty()){
            throw new IllegalArgumentException("Customer Name cannot be empty.");
        }

        this.saleDate = saleDate;
        this.soldQuantity = soldQuantity;
        this.customerName = customerName;
    }

    public String getSaleDate() {
        return saleDate;
    }

    public int getSoldQuantity() {
        return soldQuantity;
    }

    public String getCustomerName() {
        return customerName;
    }
}
