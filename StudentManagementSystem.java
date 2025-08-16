import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class StudentManagementSystem extends JFrame {
    private JTextField nameField, rollField, courseField;
    private DefaultTableModel tableModel;
    private JTable table;

    public StudentManagementSystem() {
        setTitle("Student Management System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Input fields
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        inputPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Roll No:"));
        rollField = new JTextField();
        inputPanel.add(rollField);

        inputPanel.add(new JLabel("Course:"));
        courseField = new JTextField();
        inputPanel.add(courseField);

        JButton addButton = new JButton("Add Student");
        JButton deleteButton = new JButton("Delete Student");
        inputPanel.add(addButton);
        inputPanel.add(deleteButton);

        // Table
        tableModel = new DefaultTableModel(new String[]{"Name", "Roll No", "Course"}, 0);
        table = new JTable(tableModel);
        JScrollPane tableScroll = new JScrollPane(table);

        add(inputPanel, BorderLayout.NORTH);
        add(tableScroll, BorderLayout.CENTER);

        // Load data from file
        loadData();

        // Add Student
        addButton.addActionListener(e -> {
            String name = nameField.getText();
            String roll = rollField.getText();
            String course = courseField.getText();

            if (name.isEmpty() || roll.isEmpty() || course.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields are required!");
                return;
            }

            Student student = new Student(name, roll, course);
            tableModel.addRow(new Object[]{student.getName(), student.getRollNo(), student.getCourse()});
            saveData();
            nameField.setText("");
            rollField.setText("");
            courseField.setText("");
        });

        // Delete Student
        deleteButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                tableModel.removeRow(selectedRow);
                saveData();
            } else {
                JOptionPane.showMessageDialog(this, "Please select a student to delete.");
            }
        });
    }

    // Save data to CSV
    private void saveData() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("students.csv"))) {
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                pw.println(tableModel.getValueAt(i, 0) + "," +
                           tableModel.getValueAt(i, 1) + "," +
                           tableModel.getValueAt(i, 2));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Load data from CSV
    private void loadData() {
        File file = new File("students.csv");
        if (file.exists()) {
            try (Scanner sc = new Scanner(file)) {
                while (sc.hasNextLine()) {
                    String[] data = sc.nextLine().split(",");
                    tableModel.addRow(data);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentManagementSystem().setVisible(true));
    }
}
