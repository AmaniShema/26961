package _26961.q2;

public class Entity {
    private int id;
    private String createdDate;
    private String updatedDate;

    public Entity(int id, String createdDate, String updatedDate) {
        if (id <= 0) {
            throw new IllegalArgumentException("Entity ID must be greater than 0.");
        }
        if (createdDate == null || createdDate.isEmpty() || updatedDate == null || updatedDate.isEmpty()) {
            throw new IllegalArgumentException("Created date and updated date cannot be empty.");
        }

        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }

    public int getId() {
        return id;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public String getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(String updatedDate) {
        if (updatedDate == null || updatedDate.isEmpty()) {
            throw new IllegalArgumentException("Updated date cannot be empty.");
        }
        this.updatedDate = updatedDate;
    }

    public void displayInfo() {
        System.out.println("--- Entity Info ---");
        System.out.println("ID: " + id);
        System.out.println("Created: " + createdDate);
        System.out.println("Updated: " + updatedDate);
    }
}
