package _26961.q4;

public class Entity {
    private int id;
    private String createdDate;
    private String updatedDate;

    public Entity(int id, String createdDate, String updatedDate) {
        if (id <= 0) {
            throw new IllegalArgumentException("Validation Error: ID must be greater than 0.");
        }
        if (createdDate == null || updatedDate == null) {
            throw new IllegalArgumentException("Validation Error: CreatedDate and UpdatedDate cannot be null.");
        }

        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }

    public int getId() {
        return id;
    }

    public void displayInfo() {
        System.out.println("--- Entity Info (Base) ---");
        System.out.println("ID: " + id);
        System.out.println("Created: " + createdDate);
        System.out.println("Updated: " + updatedDate);
    }
}
