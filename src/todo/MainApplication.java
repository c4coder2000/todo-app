package todo;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Calendar;
import java.util.Date;

// Commit: Replaced JavaFX UI with Swing UI
// MainApplication builds a Swing-based TODO list UI and wires it to TaskManager.
public class MainApplication {
    private TaskManager manager;
    private JFrame frame;
    private JList<Task> listView;
    private JTextField titleField;
    private JTextArea descArea;
    private JComboBox<Task.Priority> priorityCombo;
    private JComboBox<Category> categoryCombo;
    private JTextField dateField; // yyyy-MM-dd
    private JTextField timeField; // HH:mm
    private JSpinner dateSpinner;
    private JSpinner timeSpinner;
    private JTextField searchField;
    private JRadioButton rbSimple;
    private JRadioButton rbTimed;

    public MainApplication() {
        manager = new TaskManager();
    }

    private void createAndShowGUI() {
        frame = new JFrame("TODO List - Swing OOP Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1100, 600);
        frame.setLocationRelativeTo(null);

        // Left panel: JList with search
        JPanel leftPanel = new JPanel(new BorderLayout(5, 5));
        leftPanel.setBorder(BorderFactory.createTitledBorder("Tasks"));
        
        searchField = new JTextField();
        searchField.setToolTipText("Search tasks...");
        JPanel searchPanel = new JPanel(new BorderLayout());
        searchPanel.add(new JLabel("Search: "), BorderLayout.WEST);
        searchPanel.add(searchField, BorderLayout.CENTER);
        
        listView = new JList<>(manager.getListModel());
        listView.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listView.setCellRenderer(new TaskListCellRenderer());
        JScrollPane listScroll = new JScrollPane(listView);
        listScroll.setPreferredSize(new Dimension(450, 400));
        
        leftPanel.add(searchPanel, BorderLayout.NORTH);
        leftPanel.add(listScroll, BorderLayout.CENTER);

        // Right: form
        JPanel rightPanel = new JPanel(new BorderLayout(10, 10));
        rightPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Task Details"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8,8,8,8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.gridy = 0;

        titleField = new JTextField(20);
        descArea = new JTextArea(4, 20);
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);
        priorityCombo = new JComboBox<>(Task.Priority.values());
        priorityCombo.setSelectedItem(Task.Priority.MEDIUM);
        categoryCombo = new JComboBox<>(manager.getCategories().toArray(new Category[0]));
        
        // Date/Time spinners with improved UI
        Calendar cal = Calendar.getInstance();
        dateSpinner = new JSpinner(new SpinnerDateModel(cal.getTime(), null, null, Calendar.DAY_OF_MONTH));
        dateSpinner.setEditor(new JSpinner.DateEditor(dateSpinner, "yyyy-MM-dd"));
        
        Calendar timeCal = Calendar.getInstance();
        timeCal.set(Calendar.HOUR_OF_DAY, 12);
        timeCal.set(Calendar.MINUTE, 0);
        timeSpinner = new JSpinner(new SpinnerDateModel(timeCal.getTime(), null, null, Calendar.MINUTE));
        timeSpinner.setEditor(new JSpinner.DateEditor(timeSpinner, "HH:mm"));

        rbSimple = new JRadioButton("Simple Task", true);
        rbTimed = new JRadioButton("Timed Task");
        ButtonGroup bg = new ButtonGroup();
        bg.add(rbSimple); bg.add(rbTimed);

        JButton addBtn = new JButton("Add Task");
        JButton editBtn = new JButton("Edit Task");
        JButton deleteBtn = new JButton("Delete Task");
        JButton saveBtn = new JButton("Save to File");
        JButton loadBtn = new JButton("Load from File");
        
        // Style buttons
        addBtn.setBackground(new Color(76, 175, 80));
        addBtn.setForeground(Color.WHITE);
        editBtn.setBackground(new Color(33, 150, 243));
        editBtn.setForeground(Color.WHITE);
        deleteBtn.setBackground(new Color(244, 67, 54));
        deleteBtn.setForeground(Color.WHITE);
        
        // Layout fields with better spacing and labels
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.EAST;
        form.add(new JLabel("Title:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0; gbc.anchor = GridBagConstraints.WEST; gbc.weightx = 1.0;
        form.add(titleField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1; gbc.anchor = GridBagConstraints.NORTHEAST; gbc.weightx = 0;
        form.add(new JLabel("Description:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.anchor = GridBagConstraints.WEST; gbc.weightx = 1.0; gbc.weighty = 1.0; gbc.fill = GridBagConstraints.BOTH;
        form.add(new JScrollPane(descArea), gbc);
        
        gbc.gridx = 0; gbc.gridy = 2; gbc.anchor = GridBagConstraints.EAST; gbc.weightx = 0; gbc.weighty = 0; gbc.fill = GridBagConstraints.HORIZONTAL;
        form.add(new JLabel("Priority:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2; gbc.anchor = GridBagConstraints.WEST; gbc.weightx = 1.0;
        form.add(priorityCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3; gbc.anchor = GridBagConstraints.EAST; gbc.weightx = 0;
        form.add(new JLabel("Category:"), gbc);
        gbc.gridx = 1; gbc.gridy = 3; gbc.anchor = GridBagConstraints.WEST; gbc.weightx = 1.0;
        form.add(categoryCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4; gbc.anchor = GridBagConstraints.EAST; gbc.weightx = 0;
        form.add(new JLabel("Type:"), gbc);
        JPanel typePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        typePanel.add(rbSimple); typePanel.add(rbTimed);
        gbc.gridx = 1; gbc.gridy = 4; gbc.anchor = GridBagConstraints.WEST; gbc.weightx = 1.0;
        form.add(typePanel, gbc);
        
        gbc.gridx = 0; gbc.gridy = 5; gbc.anchor = GridBagConstraints.EAST; gbc.weightx = 0;
        form.add(new JLabel("Due Date:"), gbc);
        JPanel dateTimePanel = new JPanel(new GridLayout(1,2, 5, 0));
        dateTimePanel.add(dateSpinner);
        dateTimePanel.add(timeSpinner);
        gbc.gridx = 1; gbc.gridy = 5; gbc.anchor = GridBagConstraints.WEST; gbc.weightx = 1.0;
        form.add(dateTimePanel, gbc);

        JPanel buttonPanel = new JPanel(new GridLayout(2, 3, 5, 5));
        buttonPanel.add(addBtn); buttonPanel.add(editBtn); buttonPanel.add(deleteBtn);
        buttonPanel.add(saveBtn); buttonPanel.add(loadBtn); buttonPanel.add(new JLabel(""));
        gbc.gridx = 1; gbc.gridy = 6; gbc.anchor = GridBagConstraints.WEST; gbc.weightx = 1.0;
        form.add(buttonPanel, gbc);        // Filters with improved styling
        JPanel filterPanel = new JPanel(new GridBagLayout());
        filterPanel.setBorder(BorderFactory.createTitledBorder("View Options"));
        GridBagConstraints fgbc = new GridBagConstraints();
        fgbc.insets = new Insets(5,5,5,5);
        fgbc.fill = GridBagConstraints.HORIZONTAL;
        
        JComboBox<String> groupChoice = new JComboBox<>(new String[]{"Sort by Priority","Group by Category"});
        JComboBox<Object> filterPriority = new JComboBox<>();
        filterPriority.addItem("All Priorities");
        for (Task.Priority p : Task.Priority.values()) filterPriority.addItem(p);

        fgbc.gridx = 0; fgbc.gridy = 0;
        filterPanel.add(new JLabel("Sort/Group:"), fgbc);
        fgbc.gridx = 1; fgbc.gridy = 0; fgbc.weightx = 1.0;
        filterPanel.add(groupChoice, fgbc);
        fgbc.gridx = 0; fgbc.gridy = 1; fgbc.weightx = 0;
        filterPanel.add(new JLabel("Filter by Priority:"), fgbc);
        fgbc.gridx = 1; fgbc.gridy = 1; fgbc.weightx = 1.0;
        filterPanel.add(filterPriority, fgbc);

        rightPanel.add(form, BorderLayout.CENTER);
        rightPanel.add(filterPanel, BorderLayout.SOUTH);

        // Main layout
        frame.getContentPane().setLayout(new BorderLayout());
        frame.getContentPane().add(leftPanel, BorderLayout.WEST);
        frame.getContentPane().add(rightPanel, BorderLayout.CENTER);

        // Handlers
    addBtn.addActionListener(e -> onAdd());
    deleteBtn.addActionListener(e -> onDelete());
    editBtn.addActionListener(e -> onEdit());
    saveBtn.addActionListener(e -> onSave());
    loadBtn.addActionListener(e -> onLoad());

        // Add search functionality
        searchField.addActionListener(e -> performSearch());
        
        listView.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                Task t = listView.getSelectedValue();
                if (t != null) populateForm(t);
            }
        });

        filterPriority.addActionListener(e -> {
            Object sel = filterPriority.getSelectedItem();
            if (sel instanceof Task.Priority) manager.applyPriorityFilter((Task.Priority) sel);
            else manager.applyPriorityFilter(null);
        });

        groupChoice.addActionListener(e -> {
            if ("Group by Category".equals(groupChoice.getSelectedItem())) manager.sortByCategoryThenPriority();
            else manager.sortByPriority();
        });

        frame.setVisible(true);
    }
    
    private void performSearch() {
        String query = searchField.getText().toLowerCase().trim();
        if (query.isEmpty()) {
            manager.refreshModel();
            return;
        }
        
        manager.getListModel().clear();
        for (Task t : manager.getTasks()) {
            if (t.getTitle().toLowerCase().contains(query) || 
                t.getDescription().toLowerCase().contains(query) ||
                (t.getCategory() != null && t.getCategory().getName().toLowerCase().contains(query))) {
                manager.getListModel().addElement(t);
            }
        }
    }

    private void onAdd() {
        String title = titleField.getText().trim();
        if (title.isEmpty()) { JOptionPane.showMessageDialog(frame, "Title is required."); return; }
        String desc = descArea.getText();
        Task.Priority pr = (Task.Priority) priorityCombo.getSelectedItem();
        Category cat = (Category) categoryCombo.getSelectedItem();

        Task t;
        if (rbTimed.isSelected()) {
            LocalDateTime dt = getDateTimeFromSpinners();
            t = new TimedTask(title, desc, pr, cat, dt);
        } else {
            t = new SimpleTask(title, desc, pr, cat);
        }

        manager.addTask(t);
        clearForm();
    }
    
    private LocalDateTime getDateTimeFromSpinners() {
        try {
            Date dateValue = (Date) dateSpinner.getValue();
            Date timeValue = (Date) timeSpinner.getValue();
            
            Calendar dateCal = Calendar.getInstance();
            dateCal.setTime(dateValue);
            
            Calendar timeCal = Calendar.getInstance();
            timeCal.setTime(timeValue);
            
            LocalDate ld = LocalDate.of(dateCal.get(Calendar.YEAR), 
                                       dateCal.get(Calendar.MONTH) + 1, 
                                       dateCal.get(Calendar.DAY_OF_MONTH));
            LocalTime lt = LocalTime.of(timeCal.get(Calendar.HOUR_OF_DAY), 
                                       timeCal.get(Calendar.MINUTE));
            
            return LocalDateTime.of(ld, lt);
        } catch (Exception e) {
            return LocalDateTime.now();
        }
    }

    private void onDelete() {
        Task sel = listView.getSelectedValue();
        if (sel != null) manager.deleteTask(sel);
    }

    private void onEdit() {
        Task sel = listView.getSelectedValue();
        if (sel == null) return;
        String title = titleField.getText().trim();
        if (title.isEmpty()) { JOptionPane.showMessageDialog(frame, "Title is required."); return; }
        String desc = descArea.getText();
        Task.Priority pr = (Task.Priority) priorityCombo.getSelectedItem();
        Category cat = (Category) categoryCombo.getSelectedItem();

        Task updated;
        if (rbTimed.isSelected()) {
            LocalDateTime dt = getDateTimeFromSpinners();
            updated = new TimedTask(title, desc, pr, cat, dt);
        } else {
            updated = new SimpleTask(title, desc, pr, cat);
        }

        manager.updateTask(sel, updated);
    }

    private void onSave() {
        java.io.File f = new java.io.File(System.getProperty("user.dir"), "tasks.json");
        try {
            manager.saveToFile(f);
            JOptionPane.showMessageDialog(frame, "Saved to " + f.getAbsolutePath());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Failed to save: " + ex.getMessage());
        }
    }

    private void onLoad() {
        java.io.File f = new java.io.File(System.getProperty("user.dir"), "tasks.json");
        if (!f.exists()) { JOptionPane.showMessageDialog(frame, "No saved tasks.json found."); return; }
        try {
            manager.loadFromFile(f);
            JOptionPane.showMessageDialog(frame, "Loaded " + f.getAbsolutePath());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Failed to load: " + ex.getMessage());
        }
    }

    private void populateForm(Task t) {
        titleField.setText(t.getTitle());
        descArea.setText(t.getDescription());
        priorityCombo.setSelectedItem(t.getPriority());
        categoryCombo.setSelectedItem(t.getCategory());
        if (t instanceof TimedTask) {
            TimedTask tt = (TimedTask) t;
            rbTimed.setSelected(true);
            if (tt.getDueDateTime() != null) {
                setSpinnersFromDateTime(tt.getDueDateTime());
            } else {
                resetSpinners();
            }
        } else {
            rbSimple.setSelected(true);
            resetSpinners();
        }
    }
    
    private void setSpinnersFromDateTime(LocalDateTime dt) {
        Calendar dateCal = Calendar.getInstance();
        dateCal.set(dt.getYear(), dt.getMonthValue() - 1, dt.getDayOfMonth());
        dateSpinner.setValue(dateCal.getTime());
        
        Calendar timeCal = Calendar.getInstance();
        timeCal.set(Calendar.HOUR_OF_DAY, dt.getHour());
        timeCal.set(Calendar.MINUTE, dt.getMinute());
        timeSpinner.setValue(timeCal.getTime());
    }
    
    private void resetSpinners() {
        Calendar cal = Calendar.getInstance();
        dateSpinner.setValue(cal.getTime());
        cal.set(Calendar.HOUR_OF_DAY, 12);
        cal.set(Calendar.MINUTE, 0);
        timeSpinner.setValue(cal.getTime());
    }

    private void clearForm() {
        titleField.setText(""); descArea.setText(""); priorityCombo.setSelectedItem(Task.Priority.MEDIUM);
        if (categoryCombo.getItemCount()>0) categoryCombo.setSelectedIndex(0);
        rbSimple.setSelected(true);
        resetSpinners();
    }

    // Custom cell renderer for better task display
    private class TaskListCellRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index, 
                                                    boolean isSelected, boolean cellHasFocus) {
            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            
            if (value instanceof Task) {
                Task task = (Task) value;
                String text = "<html><b>" + task.getTitle() + "</b><br/>";
                text += "<small>" + task.getPriority() + " • " + 
                        (task.getCategory() != null ? task.getCategory().getName() : "No Category");
                if (task instanceof TimedTask && ((TimedTask) task).getDueDateTime() != null) {
                    text += " • Due: " + ((TimedTask) task).getDueDateTime().toLocalDate();
                }
                text += "</small></html>";
                setText(text);
                
                // Color coding by priority
                if (!isSelected) {
                    switch (task.getPriority()) {
                        case HIGH: setBackground(new Color(255, 235, 235)); break;
                        case MEDIUM: setBackground(new Color(255, 248, 235)); break;
                        case LOW: setBackground(new Color(235, 255, 235)); break;
                    }
                }
            }
            return this;
        }
    }

    public static void main(String[] args) {
        // Commit: Swing MainApplication launch
        SwingUtilities.invokeLater(() -> new MainApplication().createAndShowGUI());
    }
}
