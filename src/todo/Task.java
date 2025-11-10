package todo;

import java.time.LocalDateTime;

// Commit: Added Task base class
// Abstract base class for tasks. Demonstrates encapsulation, inheritance and polymorphism.
public abstract class Task implements Comparable<Task> {
    public enum Priority { HIGH, MEDIUM, LOW }

    private static long nextId = 1;

    private final long id;
    private String title;
    private String description;
    private Priority priority;
    private Category category;
    private final LocalDateTime createdAt;

    public Task(String title, String description, Priority priority, Category category) {
        this.id = nextId++;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.category = category;
        this.createdAt = LocalDateTime.now();
    }

    public long getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }
    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    // Polymorphic method - subclasses can provide more detail
    public abstract String getDisplayType();

    @Override
    public String toString() {
        return String.format("[%s] %s (%s)", getDisplayType(), title, priority);
    }

    @Override
    public int compareTo(Task other) {
        // Default ordering: by priority then by createdAt
        int p = other.priority.ordinal() - this.priority.ordinal();
        if (p != 0) return p;
        return this.createdAt.compareTo(other.createdAt);
    }
}
