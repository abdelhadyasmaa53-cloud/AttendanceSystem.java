import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.HashSet;
import java.util.TreeSet;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import java.awt.Color;

/*
 * Student Attendance System
 *
 * Uses:
 * 1) HashMap: بتستخدم ف ربط ال ID بتاع الطالب باسمه
 * 2) HashSet: بتسنخدم ف تسجيل حضور الطالب ولكن من غير تكرارت
 * 3) ActionListener : بتستجيب للضغط ع اي زرار ف ال GUI
 */
public class AttendanceSystem extends JFrame implements ActionListener {

    // HashMap: each student ID conect to one student name.
    private final HashMap<Integer, String> students = new HashMap<>();

    // HashSet: a student ID can appear only once in the attendance list.
    private final HashSet<Integer> attendance = new HashSet<>();

    // Store each student's study level using the student ID.
    private final HashMap<Integer, String> studentLevels = new HashMap<>();

    // GUI input fields.
    private final JTextField idField = new JTextField(12);
    private final JTextField nameField = new JTextField(12);

    // Student level choices.
    private final String[] levels = {
        "First Level",
        "Second Level",
        "Third Level",
        "Fourth Level"
    };
    private final JComboBox<String> levelComboBox = new JComboBox<>(levels);

    // Area used to display messages and reports.
    private final JTextArea outputArea = new JTextArea(14, 42);

    // GUI buttons.
    private final JButton addButton = new JButton("Add Student");
    private final JButton markButton = new JButton("Mark Attendance");
    private final JButton searchButton = new JButton("Search Student");
    private final JButton removeButton = new JButton("Remove Attendance");
    private final JButton showButton = new JButton("Show All Students");
    private final JButton clearButton = new JButton("Clear Fields");

    // Label that displays the attendance count.
    private final JLabel summaryLabel = new JLabel("Students: 0 | Present: 0 | Absent: 0");

    public AttendanceSystem() {
        // Set the window title.
        super("Student Attendance System");

        // Build the window components and connect their events.
        buildInterface();
        connectButtons();

        // Close the application when the window is closed.
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Fit the window to its components and place it in the center.
        pack();
        setLocationRelativeTo(null);
    }

    private void buildInterface() {
        // Main panel uses BorderLayout to arrange sections.
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        // Create form panel with three rows: ID, Name, and Level.
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 8, 8));

        // Labels
        JLabel idLabel = new JLabel("Student ID:");
        idLabel.setForeground(Color.WHITE);

        JLabel nameLabel = new JLabel("Student Name:");
        nameLabel.setForeground(Color.WHITE);

        JLabel levelLabel = new JLabel("Student Level:");
        levelLabel.setForeground(Color.WHITE);

        // Style the level selection box.
        levelComboBox.setBackground(new Color(55, 55, 75));
        levelComboBox.setForeground(Color.WHITE);

        // Add components
        formPanel.add(idLabel);
        formPanel.add(idField);
        formPanel.add(nameLabel);
        formPanel.add(nameField);
        formPanel.add(levelLabel);
        formPanel.add(levelComboBox);

        // Buttons panel contains all available operations.
        JPanel buttonsPanel = new JPanel(new GridLayout(2, 3, 8, 8));
        buttonsPanel.add(addButton);
        buttonsPanel.add(markButton);
        buttonsPanel.add(searchButton);
        buttonsPanel.add(removeButton);
        buttonsPanel.add(showButton);
        buttonsPanel.add(clearButton);

        // Make the output area read-only and easier to read.
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

        // Place the form and buttons at the top.
        JPanel topPanel = new JPanel(new BorderLayout(8, 8));
        topPanel.add(formPanel, BorderLayout.NORTH);
        topPanel.add(buttonsPanel);

        // Add all sections to the main panel.
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(new JScrollPane(outputArea), BorderLayout.CENTER);
        mainPanel.add(summaryLabel, BorderLayout.SOUTH);

        // Put the main panel inside the window.
        setContentPane(mainPanel);

        // Background colors
        mainPanel.setBackground(new Color(30, 40, 45));
        topPanel.setBackground(new Color(40, 40, 60));
        formPanel.setBackground(new Color(40, 40, 60));
        buttonsPanel.setBackground(new Color(40, 40, 60));

        // Input fields
        idField.setBackground(new Color(55, 55, 75));
        idField.setForeground(Color.WHITE);

        nameField.setBackground(new Color(55, 55, 75));
        nameField.setForeground(Color.WHITE);

        // Output area
        outputArea.setBackground(new Color(20, 20, 30));
        outputArea.setForeground(new Color(220, 220, 220));

       // Summary
       summaryLabel.setForeground(Color.WHITE);
    }

    private void connectButtons() {
        // Register this object as the listener for every button.
        addButton.addActionListener(this);
        markButton.addActionListener(this);
        searchButton.addActionListener(this);
        removeButton.addActionListener(this);
        showButton.addActionListener(this);
        clearButton.addActionListener(this);

        JButton[] buttons = {
    addButton, markButton, searchButton,
    removeButton, showButton, clearButton
};

for (JButton button : buttons) {
    button.setBackground(new Color(255, 105, 180));
    button.setForeground(Color.WHITE);
    button.setFocusPainted(false);
    button.setOpaque(true);
    button.setBorderPainted(false);
}
    }
    
   
    @Override
    public void actionPerformed(ActionEvent event) {
        // Check which button caused the event, then call its method.
        Object source = event.getSource();

        if (source == addButton) {
            addStudent();
        } else if (source == markButton) {
            markAttendance();
        } else if (source == searchButton) {
            searchStudent();
        } else if (source == removeButton) {
            removeAttendance();
        } else if (source == showButton) {
            showAllStudents();
        } else if (source == clearButton) {
            clearFields();
        }
    }

    private void addStudent() {
        // Read the text entered by the user.
        String idText = idField.getText().trim();
        String name = nameField.getText().trim();

        // Validate that neither field is empty.
        if (idText.isEmpty() || name.isEmpty()) {
            showMessage("Please enter both Student ID and Student Name.");
            return;
        }

        // Convert the ID from String to int.
        int id;
        try {
            id = Integer.parseInt(idText);
        } catch (NumberFormatException exception) {
            showMessage("Student ID must contain numbers only.");
            return;
        }

        // Do not allow the same student ID to be added twice.
        if (students.containsKey(id)) {
            showMessage("This Student ID already exists.");
            return;
        }

        // Get the selected study level.
        String level = (String) levelComboBox.getSelectedItem();

        // Store the student's name and level using the same ID.
        students.put(id, name);
        studentLevels.put(id, level);

        // Show a success message and update the counters.
        outputArea.append("Student added: " + id + " - " + name
                + " - " + level + "\n");
        updateSummary();
        clearFields();
    }

    private void markAttendance() {
        // Read and validate the entered ID.
        Integer id = readStudentId();
        if (id == null) {
            return;
        }

        // The student must be registered before attendance is marked.
        if (!students.containsKey(id)) {
            showMessage("Student not found. Add the student first.");
            return;
        }

        // HashSet.add returns false if this ID is already in the set.
        if (attendance.add(id)) {
            outputArea.append("Present: " + students.get(id) + " (ID: " + id + ")\n");
        } else {
            outputArea.append("Attendance already recorded for ID: " + id + "\n");
        }

        updateSummary();
    }

    private void searchStudent() {
        // Read and validate the entered ID.
        Integer id = readStudentId();
        if (id == null) {
            return;
        }

        // Check whether the ID exists in the HashMap.
        if (students.containsKey(id)) {
            String name = students.get(id);
            String level = studentLevels.get(id);
            String status = attendance.contains(id) ? "Present" : "Absent";

            outputArea.append("Student found: " + name
                    + " | ID: " + id
                    + " | Level: " + level
                    + " | Attendance: " + status + "\n");
        } else {
            outputArea.append("No student found with ID: " + id + "\n");
        }
    }

    private void removeAttendance() {
        // Read and validate the entered ID.
        Integer id = readStudentId();
        if (id == null) {
            return;
        }

        // Remove the ID from the attendance HashSet.
        if (attendance.remove(id)) {
            outputArea.append("Attendance removed for: "
                    + students.get(id) + " (ID: " + id + ")\n");
        } else {
            outputArea.append("This student is not marked as present.\n");
        }

        updateSummary();
    }

    private void showAllStudents() {
        // Check whether any students have been registered.
        if (students.isEmpty()) {
            outputArea.append("No students have been added yet.\n");
            return;
        }

        outputArea.append("\n===== STUDENT ATTENDANCE REPORT =====\n");

        // TreeSet sorts the student IDs in ascending order for display.
        for (int id : new TreeSet<>(students.keySet())) {
            String name = students.get(id);
            String level = studentLevels.get(id);
            String status = attendance.contains(id) ? "Present" : "Absent";

            outputArea.append("ID: " + id
                    + " | Name: " + name
                    + " | Level: " + level
                    + " | Status: " + status + "\n");
        }

        outputArea.append("=====================================\n");
        updateSummary();
    }

    private Integer readStudentId() {
        // Get the ID from the input field.
        String idText = idField.getText().trim();

        if (idText.isEmpty()) {
            showMessage("Please enter a Student ID.");
            return null;
        }

        // Convert the ID to an Integer safely.
        try {
            return Integer.parseInt(idText);
        } catch (NumberFormatException exception) {
            showMessage("Student ID must contain numbers only.");
            return null;
        }
    }

    private void updateSummary() {
        // Total students minus present students equals absent students.
        int total = students.size();
        int present = attendance.size();
        int absent = total - present;

        summaryLabel.setText("Students: " + total
                + " | Present: " + present
                + " | Absent: " + absent);
    }

    private void clearFields() {
        // Clear both input fields.
        idField.setText("");
        nameField.setText("");
        levelComboBox.setSelectedIndex(0);
        idField.requestFocus();
    }

    private void showMessage(String message) {
        // Display a small message dialog to the user.
        JOptionPane.showMessageDialog(this, message);
    }

    public static void main(String[] args) {
        // Create and show the GUI on Swing's Event Dispatch Thread.
        SwingUtilities.invokeLater(() -> {
            AttendanceSystem app = new AttendanceSystem();
            app.setVisible(true);
        });
    }
}
