public class Task {
    private final String description;
    private boolean isDone;

    // Constructor to create a new task
    public Task(String description) {
        this.description = description;
        this.isDone = false; // A new task is never done initially
    }

    // Getter for the description
    public String getDescription() {
        return description;
    }

    // Getter for the completion status
    public boolean isDone() {
        return isDone;
    }

    // Method to mark the task as done
    public void markAsDone() {
        this.isDone = true;
    }

    // A helpful method to display the task's state
    @Override
    public String toString() {
        return (isDone ? "[x] " : "[ ] ") + description;
    }
}