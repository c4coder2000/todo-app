package todo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Commit: Added TimedTask subclass
// Demonstrates inheritance: a task with due date/time metadata.
public class TimedTask extends Task {
    private LocalDateTime dueDateTime;

    public TimedTask(String title, String description, Priority priority, Category category, LocalDateTime dueDateTime) {
        super(title, description, priority, category);
        this.dueDateTime = dueDateTime;
    }

    public LocalDateTime getDueDateTime() { return dueDateTime; }
    public void setDueDateTime(LocalDateTime dueDateTime) { this.dueDateTime = dueDateTime; }

    @Override
    public String getDisplayType() {
        return "Timed";
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return String.format("[%s] %s (%s) - due %s", getDisplayType(), getTitle(), getPriority(),
                dueDateTime != null ? dueDateTime.format(fmt) : "(no due)");
    }
}
