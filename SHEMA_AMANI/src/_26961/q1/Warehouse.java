package _26961.q1;

public class Warehouse extends Entity {
    private String warehouseName;
    private String location;
    private String contactNumber;

    public Warehouse(long id, String createdDate, String updatedDate,
                     String warehouseName, String location, String contactNumber) {

        super(id, createdDate, updatedDate);

        if (warehouseName == null || warehouseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Warehouse Name cannot be empty.");
        }
        if (location == null || location.trim().isEmpty()) {
            throw new IllegalArgumentException("Location cannot be empty.");
        }

        if (contactNumber == null || !contactNumber.matches("\\d{10}")) {
            throw new IllegalArgumentException("Contact Number must be exactly 10 digits.");
        }

        this.warehouseName = warehouseName;
        this.location = location;
        this.contactNumber = contactNumber;
    }

    public String getWarehouseName() {
        return warehouseName;
    }

    public String getLocation() {
        return location;
    }

    public String getContactNumber() {
        return contactNumber;
    }
}
