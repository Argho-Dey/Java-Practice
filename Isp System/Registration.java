import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class Registration implements ActionListener {
        private JFrame frame;
        private JTextField nameField, EmailField;
        private JPasswordField passwordField, confPasswordField;
        private JComboBox<String> genderBox;

        public Registration() {
            frame = new JFrame("User Registration");

            JPanel backgroundPanel = new JPanel();
            backgroundPanel.setLayout(null);
            backgroundPanel.setBackground(Color.DARK_GRAY);

            JLabel nameLabel = new JLabel("Name:");
            nameLabel.setBounds(50, 50, 100, 30);
            nameLabel.setForeground(Color.WHITE);
            backgroundPanel.add(nameLabel);

            nameField = new JTextField();
            nameField.setBounds(200, 50, 200, 30);
            backgroundPanel.add(nameField);

            JLabel EmailLabel = new JLabel("Email:");
            EmailLabel.setBounds(50, 100, 100, 30);
            EmailLabel.setForeground(Color.WHITE);
            backgroundPanel.add(EmailLabel);

            EmailField = new JTextField();
            EmailField.setBounds(200, 100, 200, 30);
            backgroundPanel.add(EmailField);

            JLabel passwordLabel = new JLabel("Password:");
            passwordLabel.setBounds(50, 150, 100, 30);
            passwordLabel.setForeground(Color.WHITE);
            backgroundPanel.add(passwordLabel);

            passwordField = new JPasswordField();
            passwordField.setBounds(200, 150, 200, 30);
            backgroundPanel.add(passwordField);

            JLabel confPasswordLabel = new JLabel("Confirm Password:");
            confPasswordLabel.setBounds(50, 200, 150, 30);
            confPasswordLabel.setForeground(Color.WHITE);
            backgroundPanel.add(confPasswordLabel);

            confPasswordField = new JPasswordField();
            confPasswordField.setBounds(200, 200, 200, 30);
            backgroundPanel.add(confPasswordField);

            JLabel genderLabel = new JLabel("Gender:");
            genderLabel.setBounds(50, 250, 100, 30);
            genderLabel.setForeground(Color.WHITE);
            backgroundPanel.add(genderLabel);

            String[] genders = { "Male", "Female", "Other" };
            genderBox = new JComboBox<>(genders);
            genderBox.setBounds(200, 250, 200, 30);
            backgroundPanel.add(genderBox);

            JButton registerButton = new JButton("Register");
            registerButton.setBounds(150, 300, 150, 40);
            registerButton.addActionListener(this);
            backgroundPanel.add(registerButton);

            frame.setContentPane(backgroundPanel);
            frame.setSize(500, 400);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            String name = nameField.getText();
            String Email = EmailField.getText();
            String password = new String(passwordField.getPassword());
            String confirmPassword = new String(confPasswordField.getPassword());
            String gender = (String) genderBox.getSelectedItem();

            if (name.isEmpty() || Email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please fill in all fields.");
                return;
            }

            if (!password.equals(confirmPassword)) {
                JOptionPane.showMessageDialog(frame, "Passwords do not match.");
                return;
            }

            try (BufferedWriter writer = new BufferedWriter(new FileWriter("userdata.txt", true))) {
                writer.write(name + "," + Email + "," + password + "," + gender);
                writer.newLine();
                JOptionPane.showMessageDialog(frame, "Registration successful!");
                frame.dispose();
                new ISPSystem(); 
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }