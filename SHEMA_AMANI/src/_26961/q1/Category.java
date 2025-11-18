package _26961.q1;

public class Category extends Warehouse {
    private String categoryName;
    private String categoryCode;

    public Category(long id, String createdDate, String updatedDate,
                    String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber);

        if (categoryName == null || categoryName.trim().isEmpty()) {
            throw new IllegalArgumentException("Category Name cannot be empty.");
        }
        if (categoryCode == null || categoryCode.length() <= 3) {
            throw new IllegalArgumentException("Category Code must be longer than 3 characters.");
        }
        if (!categoryCode.matches("^[a-zA-Z0-9]+$")) {
            throw new IllegalArgumentException("Category Code must be alphanumeric only.");
        }

        this.categoryName = categoryName;
        this.categoryCode = categoryCode;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public String getCategoryCode() {
        return categoryCode;
    }
}
