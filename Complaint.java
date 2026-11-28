public class Complaint {
    private static int nextId = 1001;

    private int id;
    private String problemType;
    private String description;
    private String location;
    private String photoPath;
    private int priority; // 1 = low, 5 = very urgent
    private String status;

    public Complaint(String problemType, String description,
                     String location, String photoPath, int priority) {
        this.id = nextId++;
        this.problemType = problemType;
        this.description = description;
        this.location = location;
        this.photoPath = photoPath;
        this.priority = priority;
        this.status = "Pending";
    }

    public int getId() {
        return id;
    }

    public String getProblemType() {
        return problemType;
    }

    public String getDescription() {
        return description;
    }

    public String getLocation() {
        return location;
    }

    public String getPhotoPath() {
        return photoPath;
    }

    public int getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String toString() {
        return "ID: " + id
                + " | Type: " + problemType
                + " | Location: " + location
                + " | Priority: " + priority + "/5"
                + " | Status: " + status
                + "\nDescription: " + description
                + "\nPhoto path: " + photoPath;
    }
}
