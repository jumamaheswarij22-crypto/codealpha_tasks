import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Student {
    private String name;
    private double grade;

    public Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public double getGrade() {
        return grade;
    }
}

public class StudentGradeManagerGUI extends JFrame {
    private ArrayList<Student> students = new ArrayList<>();

    private JTextField nameField;
    private JTextField gradeField;
    private JTextArea reportArea;

    public StudentGradeManagerGUI() {
        setTitle("Student Grade Management System");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ----- Top panel for input -----
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Enter Student Details"));

        inputPanel.add(new JLabel("Student Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Student Grade (0-100):"));
        gradeField = new JTextField();
        inputPanel.add(gradeField);

        JButton addButton = new JButton("Add Student");
        JButton reportButton = new JButton("Show Report");

        inputPanel.add(addButton);
        inputPanel.add(reportButton);

        add(inputPanel, BorderLayout.NORTH);

        // ----- Text area for displaying results -----
        reportArea = new JTextArea();
        reportArea.setEditable(false);
        reportArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        reportArea.setBorder(BorderFactory.createTitledBorder("Summary Report"));

        JScrollPane scrollPane = new JScrollPane(reportArea);
        add(scrollPane, BorderLayout.CENTER);

        // ----- Button Actions -----
        addButton.addActionListener(e -> addStudent());
        reportButton.addActionListener(e -> showReport());
    }

    private void addStudent() {
        String name = nameField.getText().trim();
        String gradeText = gradeField.getText().trim();

        if (name.isEmpty() || gradeText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both name and grade.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            double grade = Double.parseDouble(gradeText);
            if (grade < 0 || grade > 100) {
                JOptionPane.showMessageDialog(this, "Grade must be between 0 and 100.", "Invalid Grade", JOptionPane.WARNING_MESSAGE);
                return;
            }

            students.add(new Student(name, grade));
            JOptionPane.showMessageDialog(this, "Student added successfully!");
            nameField.setText("");
            gradeField.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid numeric grade.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showReport() {
        if (students.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No student data available.", "Report Error", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        double total = 0;
        double highest = Double.MIN_VALUE;
        double lowest = Double.MAX_VALUE;
        String topStudent = "";
        String lowStudent = "";

        StringBuilder report = new StringBuilder();
        report.append(String.format("%-20s %-10s%n", "Student Name", "Grade"));
        report.append("------------------------------------\n");

        for (Student s : students) {
            report.append(String.format("%-20s %-10.2f%n", s.getName(), s.getGrade()));
            total += s.getGrade();

            if (s.getGrade() > highest) {
                highest = s.getGrade();
                topStudent = s.getName();
            }

            if (s.getGrade() < lowest) {
                lowest = s.getGrade();
                lowStudent = s.getName();
            }
        }

        double average = total / students.size();

        report.append("------------------------------------\n");
        report.append(String.format("Average Grade: %.2f%n", average));
        report.append(String.format("Highest Grade: %.2f (%s)%n", highest, topStudent));
        report.append(String.format("Lowest Grade : %.2f (%s)%n", lowest, lowStudent));

        reportArea.setText(report.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            StudentGradeManagerGUI frame = new StudentGradeManagerGUI();
            frame.setVisible(true);
        });
    }
}