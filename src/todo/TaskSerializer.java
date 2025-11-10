package todo;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// Commit: Added TaskSerializer for JSON persistence
// Lightweight JSON writer/parser tailored to the internal data shape. No external libs used.
public class TaskSerializer {
    public static String escape(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n");
    }

    public static String toJson(List<Task> tasks) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        boolean first = true;
        for (Task t : tasks) {
            if (!first) sb.append(',');
            first = false;
            sb.append('{');
            sb.append("\"type\":\"").append(escape(t.getDisplayType())).append("\"");
            sb.append(',');
            sb.append("\"title\":\"").append(escape(t.getTitle())).append("\"");
            sb.append(',');
            sb.append("\"description\":\"").append(escape(t.getDescription())).append("\"");
            sb.append(',');
            sb.append("\"priority\":\"").append(t.getPriority().name()).append("\"");
            sb.append(',');
            sb.append("\"category\":\"").append(escape(t.getCategory() != null ? t.getCategory().getName() : "")).append("\"");
            sb.append(',');
            String due = "";
            if (t instanceof TimedTask) {
                LocalDateTime dt = ((TimedTask) t).getDueDateTime();
                due = dt != null ? dt.toString() : "";
            }
            sb.append("\"due\":\"").append(escape(due)).append("\"");
            sb.append(',');
            sb.append("\"created\":\"").append(t.getCreatedAt().toString()).append("\"");
            sb.append('}');
        }
        sb.append("]");
        return sb.toString();
    }

    private static String unescape(String s) {
        if (s == null) return "";
        return s.replace("\\n", "\n").replace("\\\"", "\"").replace("\\\\", "\\");
    }

    private static String extractField(String obj, String key) {
        // Find the pattern "key" and then the next '"' that opens the value. This is a simple parser
        // tailored to the serializer's output (no nested structures or escaped edge cases beyond basic ones).
        String keyToken = '"' + key + '"';
        int idx = obj.indexOf(keyToken);
        if (idx < 0) return null;
        int colon = obj.indexOf(':', idx + keyToken.length());
        if (colon < 0) return null;
        int firstQuote = obj.indexOf('"', colon + 1);
        if (firstQuote < 0) return null;
        StringBuilder val = new StringBuilder();
        for (int i = firstQuote + 1; i < obj.length(); i++) {
            char c = obj.charAt(i);
            if (c == '"' && obj.charAt(i - 1) != '\\') break;
            val.append(c);
        }
        return unescape(val.toString());
    }

    public static List<Task> fromJson(String json) {
        List<Task> out = new ArrayList<>();
        if (json == null) return out;
        int i = 0;
        while (i < json.length()) {
            int objStart = json.indexOf('{', i);
            if (objStart < 0) break;
            int objEnd = json.indexOf('}', objStart);
            if (objEnd < 0) break;
            String obj = json.substring(objStart, objEnd + 1);
            String type = extractField(obj, "type");
            String title = extractField(obj, "title");
            String desc = extractField(obj, "description");
            String priority = extractField(obj, "priority");
            String category = extractField(obj, "category");
            String due = extractField(obj, "due");

            Task.Priority pr = Task.Priority.MEDIUM;
            try { pr = Task.Priority.valueOf(priority); } catch (Exception ignored) {}

            Category cat = new Category(category != null && !category.isEmpty() ? category : "Uncategorized");

            if ("Timed".equalsIgnoreCase(type)) {
                LocalDateTime dt = null;
                try { if (due != null && !due.isEmpty()) dt = LocalDateTime.parse(due); } catch (Exception ignored) {}
                out.add(new TimedTask(title, desc, pr, cat, dt));
            } else {
                out.add(new SimpleTask(title, desc, pr, cat));
            }

            i = objEnd + 1;
        }
        return out;
    }

    public static void writeToFile(File file, List<Task> tasks) throws IOException {
        try (Writer w = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), "UTF-8"))) {
            w.write(toJson(tasks));
        }
    }

    public static String readFromFile(File file) throws IOException {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader r = new BufferedReader(new InputStreamReader(new FileInputStream(file), "UTF-8"))) {
            String line;
            while ((line = r.readLine()) != null) { sb.append(line); }
        }
        return sb.toString();
    }
}
