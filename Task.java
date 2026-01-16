class Task {
    private String title;
    private String description;
    private String status;
    // Constructor
    public Task(String title, String description) {
        this.title = title;
        this.description = description;
        this.status = "Incomplete"; // Default status
    }
    // Getters and Setters
    public String getTitle() {
        return title;
    }
    public String getDescription() {
        return description;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    @Override
    public String toString() {
        return "Title: " + title + ", Description: " + description + ", Status: " +
                status;
    }
}