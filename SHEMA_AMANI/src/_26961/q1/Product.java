package _26961.q1;

public class Product extends Supplier {
    private String productName;
    private double unitPrice;
    private int stockLimit;

    public Product(long id, String createdDate, String updatedDate, String warehouseName, String location, String contactNumber,
                   String categoryName, String categoryCode, String supplierName, String supplierEmail, String supplierPhone,
                   String productName, double unitPrice, int stockLimit) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone);

        if (productName == null || productName.trim().isEmpty()) {
            throw new IllegalArgumentException("Product Name cannot be empty.");
        }

        if (unitPrice <= 0) {
            throw new IllegalArgumentException("Unit Price must be greater than 0.");
        }

        if (stockLimit < 0) {
            throw new IllegalArgumentException("Stock Limit cannot be negative.");
        }

        this.productName = productName;
        this.unitPrice = unitPrice;
        this.stockLimit = stockLimit;
    }

    public String getProductName() {
        return productName;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getStockLimit() {
        return stockLimit;
    }
}
