import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.HashMap;

public class Main extends JFrame {

    StudentManagement manager = new StudentManagement();

    HashMap<String, AcademicRecord> academicRecords = new HashMap<>();

    JTextField usnField, nameField, branchField;
    JTextField semesterField, emailField, phoneField;
    JTextField searchField;

    JTextField[] markFields = new JTextField[5];

    DefaultTableModel tableModel;
    JTable studentTable;

    JLabel totalLabel;
    JLabel resultLabel;

    public Main() {

        setTitle("StudentSphere - Student Record Management");
        setSize(1050, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();

        tabs.addTab("Dashboard", createDashboard());
        tabs.addTab("Manage Students", createStudentPanel());
        tabs.addTab("Academic Records", createAcademicPanel());

        add(tabs);
        refreshTable();

        setVisible(true);
    }

    // Dashboard
    private JPanel createDashboard() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(235, 240, 255));

        JLabel heading = new JLabel(
            "Welcome to StudentSphere", JLabel.CENTER);

        heading.setFont(new Font("Arial", Font.BOLD, 30));
        heading.setForeground(new Color(65, 75, 145));

        totalLabel = new JLabel("Total Students: 0", JLabel.CENTER);
        totalLabel.setFont(new Font("Arial", Font.BOLD, 22));

        JLabel description = new JLabel(
            "Smart Student Record Management System",
            JLabel.CENTER);

        description.setFont(new Font("Arial", Font.PLAIN, 18));

        JPanel content = new JPanel(new GridLayout(3, 1, 10, 20));
        content.setBackground(new Color(235, 240, 255));
        content.setBorder(BorderFactory.createEmptyBorder(100, 30, 100, 30));

        content.add(heading);
        content.add(description);
        content.add(totalLabel);

        panel.add(content, BorderLayout.CENTER);

        return panel;
    }

    // Student management panel
    private JPanel createStudentPanel() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder(
            "Student Information"));

        usnField = new JTextField();
        nameField = new JTextField();
        branchField = new JTextField();
        semesterField = new JTextField();
        emailField = new JTextField();
        phoneField = new JTextField();

        form.add(new JLabel("USN:"));
        form.add(usnField);

        form.add(new JLabel("Student Name:"));
        form.add(nameField);

        form.add(new JLabel("Branch:"));
        form.add(branchField);

        form.add(new JLabel("Semester:"));
        form.add(semesterField);

        form.add(new JLabel("Email:"));
        form.add(emailField);

        form.add(new JLabel("Phone:"));
        form.add(phoneField);

        JButton addButton = new JButton("Add Student");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        JButton clearButton = new JButton("Clear");

        form.add(addButton);
        form.add(updateButton);
        form.add(deleteButton);
        form.add(clearButton);

        String[] columns = {
            "USN", "Name", "Branch", "Semester", "Email", "Phone"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        studentTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(studentTable);

        JPanel searchPanel = new JPanel();

        searchField = new JTextField(15);
        JButton searchButton = new JButton("Search");
        JButton showAllButton = new JButton("Show All");

        searchPanel.add(new JLabel("Search by USN:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(showAllButton);

        JPanel top = new JPanel(new BorderLayout());
        top.add(form, BorderLayout.CENTER);
        top.add(searchPanel, BorderLayout.SOUTH);

        panel.add(top, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Add student
        addButton.addActionListener(e -> {

            try {

                String usn = usnField.getText().trim();
                String name = nameField.getText().trim();
                String branch = branchField.getText().trim();
                int semester = Integer.parseInt(
                    semesterField.getText().trim());

                String email = emailField.getText().trim();
                String phone = phoneField.getText().trim();

                if (usn.isEmpty() || name.isEmpty()
                    || branch.isEmpty() || email.isEmpty()
                    || phone.isEmpty()) {

                    JOptionPane.showMessageDialog(this,
                        "Please fill all fields!");
                    return;
                }

                if (semester < 1 || semester > 8) {
                    JOptionPane.showMessageDialog(this,
                        "Enter a valid semester (1-8).");
                    return;
                }

                if (manager.searchStudent(usn) != null) {
                    JOptionPane.showMessageDialog(this,
                        "USN already exists!");
                    return;
                }

                Student student = new Student(
                    usn, name, branch, semester, email, phone);

                manager.addStudent(student);

                refreshTable();
                clearFields();

                JOptionPane.showMessageDialog(this,
                    "Student added successfully!");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                    "Enter a valid semester number!");
            }
        });

        // Select student from table
        studentTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()
                && studentTable.getSelectedRow() != -1) {

                int row = studentTable.getSelectedRow();

                usnField.setText(tableModel.getValueAt(row, 0).toString());
                nameField.setText(tableModel.getValueAt(row, 1).toString());
                branchField.setText(tableModel.getValueAt(row, 2).toString());
                semesterField.setText(tableModel.getValueAt(row, 3).toString());
                emailField.setText(tableModel.getValueAt(row, 4).toString());
                phoneField.setText(tableModel.getValueAt(row, 5).toString());
            }
        });

        // Update student
        updateButton.addActionListener(e -> {

            try {

                boolean updated = manager.updateStudent(
                    usnField.getText().trim(),
                    nameField.getText().trim(),
                    branchField.getText().trim(),
                    Integer.parseInt(semesterField.getText().trim()),
                    emailField.getText().trim(),
                    phoneField.getText().trim()
                );

                if (updated) {
                    refreshTable();
                    clearFields();

                    JOptionPane.showMessageDialog(this,
                        "Student updated successfully!");
                } else {
                    JOptionPane.showMessageDialog(this,
                        "Student not found!");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                    "Enter a valid semester!");
            }
        });

        // Delete student
        deleteButton.addActionListener(e -> {

            String usn = usnField.getText().trim();

            int confirm = JOptionPane.showConfirmDialog(this,
                "Delete this student record?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {

                if (manager.deleteStudent(usn)) {
                    academicRecords.remove(usn);
                    refreshTable();
                    clearFields();

                    JOptionPane.showMessageDialog(this,
                        "Student deleted successfully!");
                } else {
                    JOptionPane.showMessageDialog(this,
                        "Student not found!");
                }
            }
        });

        clearButton.addActionListener(e -> clearFields());

        // Search student
        searchButton.addActionListener(e -> {

            Student student = manager.searchStudent(
                searchField.getText().trim());

            tableModel.setRowCount(0);

            if (student != null) {
                addStudentToTable(student);
            } else {
                JOptionPane.showMessageDialog(this,
                    "No student found!");
            }
        });

        showAllButton.addActionListener(e -> refreshTable());

        return panel;
    }

    // Academic records panel
    private JPanel createAcademicPanel() {

        JPanel panel = new JPanel(new BorderLayout(15, 15));

        JPanel form = new JPanel(new GridLayout(7, 2, 10, 10));

        form.setBorder(BorderFactory.createTitledBorder(
            "Academic Performance Analyzer"));

        JTextField academicUsn = new JTextField();

        form.add(new JLabel("Student USN:"));
        form.add(academicUsn);

        for (int i = 0; i < 5; i++) {
            markFields[i] = new JTextField();

            form.add(new JLabel("Subject " + (i + 1) + " Marks:"));
            form.add(markFields[i]);
        }

        JButton calculateButton = new JButton("Calculate Result");

        form.add(new JLabel(""));
        form.add(calculateButton);

        resultLabel = new JLabel(
            "Enter marks to view academic performance.",
            JLabel.CENTER);

        resultLabel.setFont(new Font("Arial", Font.BOLD, 18));

        panel.add(form, BorderLayout.CENTER);
        panel.add(resultLabel, BorderLayout.SOUTH);

        calculateButton.addActionListener(e -> {

            try {

                String usn = academicUsn.getText().trim();

                if (manager.searchStudent(usn) == null) {
                    JOptionPane.showMessageDialog(this,
                        "Student USN does not exist!");
                    return;
                }

                double[] marks = new double[5];

                for (int i = 0; i < 5; i++) {

                    marks[i] = Double.parseDouble(
                        markFields[i].getText().trim());

                    if (marks[i] < 0 || marks[i] > 100) {
                        JOptionPane.showMessageDialog(this,
                            "Marks must be between 0 and 100!");
                        return;
                    }
                }

                AcademicRecord record = new AcademicRecord(marks);

                academicRecords.put(usn, record);

                resultLabel.setText(
                    "<html><center>Total: "
                    + record.calculateTotal()
                    + " | Percentage: "
                    + String.format("%.2f",
                        record.calculatePercentage())
                    + "% | Grade: "
                    + record.calculateGrade()
                    + "</center></html>");

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(this,
                    "Please enter valid marks!");
            }
        });

        return panel;
    }

    // Display student in table
    private void addStudentToTable(Student student) {

        tableModel.addRow(new Object[] {
            student.getUsn(),
            student.getName(),
            student.getBranch(),
            student.getSemester(),
            student.getEmail(),
            student.getPhone()
        });
    }

    // Refresh student table
    private void refreshTable() {

        if (tableModel == null)
            return;

        tableModel.setRowCount(0);

        for (Student student : manager.getAllStudents()) {
            addStudentToTable(student);
        }

        totalLabel.setText(
            "Total Students: " + manager.getTotalStudents());
    }

    // Clear input fields
    private void clearFields() {

        usnField.setText("");
        nameField.setText("");
        branchField.setText("");
        semesterField.setText("");
        emailField.setText("");
        phoneField.setText("");
        studentTable.clearSelection();
    }

    // Main method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Main();
        });
    }
}

