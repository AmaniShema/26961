package _26961.q1;


public class Entity {
    private long id;
    private String createdDate;
    private String updatedDate;

    public Entity(long id, String createdDate, String updatedDate) {
        if (id <= 0) {
            throw new IllegalArgumentException("Entity ID must be greater than 0.");
        }

        if (createdDate == null || createdDate.trim().isEmpty() ||
                updatedDate == null || updatedDate.trim().isEmpty()) {
            throw new IllegalArgumentException("Created Date and Updated Date cannot be null or empty.");
        }

        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }
    public long getId() {
        return id;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public String getUpdatedDate() {
        return updatedDate;
    }

}