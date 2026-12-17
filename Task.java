// Task.java
public class Task {

    private String title;
    private String description;
    private boolean isCompleted;

    // Constructor
    public Task(String title, String description) {
        this.title = title;
        this.description = description;
        this.isCompleted = false;
    }

    // Getters and setters (Encapsulation)
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }

    // Polymorphic method
    public String getDetails() {
        return "Title: " + title +
               "\nDescription: " + description +
               "\nStatus: " + (isCompleted ? "Completed" : "Pending");
    }
}
