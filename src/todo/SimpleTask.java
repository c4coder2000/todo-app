package todo;

// Commit: Added SimpleTask subclass
// A basic task with no extra metadata.
public class SimpleTask extends Task {

    public SimpleTask(String title, String description, Priority priority, Category category) {
        super(title, description, priority, category);
    }

    @Override
    public String getDisplayType() {
        return "Simple";
    }
}
