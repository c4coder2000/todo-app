package todo;

import javax.swing.DefaultListModel;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// Commit: Replaced JavaFX TaskManager with Swing-friendly TaskManager
// Encapsulates task storage and CRUD operations. Maintains an internal list and a DefaultListModel
// so a Swing JList can be bound directly to the model.
public class TaskManager {
    private final List<Task> tasks = new ArrayList<>();
    private final List<Category> categories = new ArrayList<>();
    private final DefaultListModel<Task> model = new DefaultListModel<>();

    public TaskManager() {
        // Seed some default categories
        categories.add(new Category("Work"));
        categories.add(new Category("Personal"));
        categories.add(new Category("Study"));

        // Try to load saved tasks from default file; otherwise seed sample data
        java.io.File df = getDefaultFile();
        if (df.exists()) {
            try {
                String json = TaskSerializer.readFromFile(df);
                List<Task> loaded = TaskSerializer.fromJson(json);
                for (Task t : loaded) addTask(t);
            } catch (Exception ex) {
                // fallback to seed
                addTask(new SimpleTask("Buy groceries", "Milk, Eggs, Bread", Task.Priority.MEDIUM, categories.get(1)));
                addTask(new TimedTask("Finish lab report", "Complete sections 1-4", Task.Priority.HIGH, categories.get(2), LocalDateTime.now().plusDays(2)));
            }
        } else {
            addTask(new SimpleTask("Buy groceries", "Milk, Eggs, Bread", Task.Priority.MEDIUM, categories.get(1)));
            addTask(new TimedTask("Finish lab report", "Complete sections 1-4", Task.Priority.HIGH, categories.get(2), LocalDateTime.now().plusDays(2)));
        }
    }

    public DefaultListModel<Task> getListModel() { return model; }
    public List<Category> getCategories() { return categories; }
    public List<Task> getTasks() { return tasks; }

    public void addCategory(Category c) {
        if (!categories.contains(c)) categories.add(c);
    }

    public void addTask(Task t) {
        tasks.add(t);
        model.addElement(t);
        saveDefault();
    }

    public void updateTask(Task original, Task updated) {
        int idx = tasks.indexOf(original);
        if (idx >= 0) {
            tasks.set(idx, updated);
            model.set(idx, updated);
            saveDefault();
        }
    }

    public void deleteTask(Task t) {
        int idx = tasks.indexOf(t);
        if (idx >= 0) {
            tasks.remove(idx);
            model.remove(idx);
            saveDefault();
        }
    }

    public void sortByCategoryThenPriority() {
        tasks.sort(Comparator.comparing((Task t) -> t.getCategory() != null ? t.getCategory().getName() : "").thenComparing(Comparator.naturalOrder()));
        refreshModel();
    }

    public void sortByPriority() {
        tasks.sort(Comparator.naturalOrder());
        refreshModel();
    }

    public void applyPriorityFilter(Task.Priority priority) {
        model.clear();
        for (Task t : tasks) {
            if (priority == null || t.getPriority() == priority) model.addElement(t);
        }
    }

    public void refreshModel() {
        model.clear();
        for (Task t : tasks) model.addElement(t);
        saveDefault();
    }

    private java.io.File getDefaultFile() {
        return new java.io.File(System.getProperty("user.dir"), "tasks.json");
    }

    public void saveToFile(java.io.File f) throws java.io.IOException {
        TaskSerializer.writeToFile(f, tasks);
    }

    public void loadFromFile(java.io.File f) throws java.io.IOException {
        String json = TaskSerializer.readFromFile(f);
        List<Task> loaded = TaskSerializer.fromJson(json);
        tasks.clear();
        model.clear();
        for (Task t : loaded) addTask(t);
    }

    public void saveDefault() {
        try {
            saveToFile(getDefaultFile());
        } catch (Exception ignored) { }
    }

    public void loadDefault() {
        try { loadFromFile(getDefaultFile()); } catch (Exception ignored) { }
    }
}
