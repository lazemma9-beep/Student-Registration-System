import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentGUI extends JFrame {

    private JTextField nameField;
    private JTextField courseField;
    private JTextArea outputArea;

    public StudentGUI() {

        setTitle("Student Registration System");
        setSize(550, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new FlowLayout());

        add(new JLabel("Name:"));

        nameField = new JTextField(20);
        add(nameField);

        add(new JLabel("Course / Department:"));

        courseField = new JTextField(20);
        add(courseField);

        // Radio Buttons
        JRadioButton studentButton = new JRadioButton("Student", true);
        JRadioButton lecturerButton = new JRadioButton("Lecturer");

        ButtonGroup group = new ButtonGroup();
        group.add(studentButton);
        group.add(lecturerButton);

        add(studentButton);
        add(lecturerButton);

        JButton registerButton = new JButton("Register");
        JButton clearButton = new JButton("Clear");

        add(registerButton);
        add(clearButton);

        outputArea = new JTextArea(10, 30);
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea));

        // Register Button
        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String name = nameField.getText();
                String value = courseField.getText();

                Person person;

                if (studentButton.isSelected()) {

                    person = new Student(name, value);

                    JOptionPane.showMessageDialog(
                            null,
                            "Student Registered Successfully!"
                    );

                } else {

                    person = new Lecturer(name, value);

                    JOptionPane.showMessageDialog(
                            null,
                            "Lecturer Registered Successfully!"
                    );
                }

                outputArea.setText(
                        "REGISTRATION DETAILS\n\n" +
                        person.displayInfo()
                );
            }
        });

        // Clear Button
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                nameField.setText("");
                courseField.setText("");
                outputArea.setText("");

            }
        });
    }

    public static void main(String[] args) {
        new StudentGUI().setVisible(true);
    }
}