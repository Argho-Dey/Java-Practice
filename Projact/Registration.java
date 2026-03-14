import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.Arrays;
import java.util.Calendar;

class Registration implements ActionListener {
    private JFrame frame;
    private JTextField nameField, userNameField;
    private JPasswordField passwordField, confPasswordField;
    private JComboBox<String> genderBox;
    private JComboBox<String>  month, date, year;


    public Registration() {
        Calendar selectedDate = Calendar.getInstance();
        int YEAR = selectedDate.get(Calendar.YEAR);

//        Arrays.toString(years);
//        for(int i=0; i<years.length; i++){
//            System.out.println(years[i]);
//        }

//
//        month = new JComboBox<>(months);
//        month.setFont(new Font("Arial", Font.PLAIN, 15));
//        year.setBounds(300, 250, 20, 20);
//        frame.add(month);










        frame = new JFrame("Registration");
        frame.setSize(600, 600);
        frame.setLayout(null);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 50, 100, 30);
        frame.add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(200, 50, 200, 30);
        frame.add(nameField);

        JLabel userNameLabel = new JLabel("User Name:");
        userNameLabel.setBounds(50, 100, 100, 30);
        frame.add(userNameLabel);

        userNameField = new JTextField();
        userNameField.setBounds(200, 100, 200, 30);
        frame.add(userNameField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(50, 150, 100, 30);
        frame.add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(200, 150, 200, 30);
        frame.add(passwordField);

        JLabel confPasswordLabel = new JLabel("Confirm Password:");
        confPasswordLabel.setBounds(50, 200, 150, 30);
        frame.add(confPasswordLabel);

        confPasswordField = new JPasswordField();
        confPasswordField.setBounds(200, 200, 200, 30);
        frame.add(confPasswordField);

        JLabel DoB = new JLabel("Date of Birth:");
        DoB.setBounds(50, 250, 100, 30);
        frame.add(DoB);

        String dates[] = new String [31];
        for(int i=0; i<dates.length; i++){
            dates[i] = String.valueOf(i+1);
        }
        date = new JComboBox<>(dates);
        date.setBounds(200, 250, 50, 30);
        frame.add(date);

        String months[] = {"January", "February", "March", "April", "May", "Jun", "July", "August", "September", "October", "November", "December"};
        month = new JComboBox<>(months);
        month.setBounds(250, 250, 100, 30);
        frame.add(month);

        String years[];
        int size =YEAR-1900+1;
        years = new String [size];
        for(int i=0; i<years.length; i++){
            years[i] = String.valueOf(1900+i);//I want to Start DOF from 1900.
        }

        year = new JComboBox<>(years);
        year.setFont(new Font("Arial", Font.PLAIN, 15));
        year.setBounds(350, 250, 80, 30);
        frame.add(year);

        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(50, 300, 100, 30);
        frame.add(genderLabel);

        String[] genders = {"Male", "Female", "Other"};
        genderBox = new JComboBox<>(genders);
        genderBox.setBounds(200, 300, 200, 30);
        frame.add(genderBox);

        JButton registerButton = new JButton("Register");
        registerButton.setBounds(200, 350, 100, 30);
        registerButton.addActionListener(this);
        frame.add(registerButton);

        JButton clearButton = new JButton("Clear");
        clearButton.setBounds(360, 350, 100, 30);
        clearButton.addActionListener(this);
        frame.add(clearButton);

        JLabel loginLabel = new JLabel("Already Registered? Login");
        loginLabel.setForeground(Color.BLUE);
        loginLabel.setBounds(200, 400, 200, 30);
        loginLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        loginLabel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                frame.dispose();
                new Login();
            }
        });
        frame.add(loginLabel);

        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof JButton) {
            JButton button = (JButton) e.getSource();
            if (button.getText().equals("Register")) {
                String name = nameField.getText();
                String userName = userNameField.getText();
                String password = new String(passwordField.getPassword());
                String confPassword = new String(confPasswordField.getPassword());
                boolean check = password.equals(confPassword);
                String gender = (String) genderBox.getSelectedItem();

                // Check for empty fields
                if (name.isEmpty() || userName.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please fill all fields!");
                    return;
                }

                // Check for existing userName
                else if (isUserNameExists(userName)) {
                    JOptionPane.showMessageDialog(frame, "User with this userName already exists!");
                    return;
                }else if(check==false){
                    passwordField.setBorder(BorderFactory.createLineBorder(Color.RED));
                    confPasswordField.setBorder(BorderFactory.createLineBorder(Color.RED));

                    confPasswordField.setText("");
                    JOptionPane.showMessageDialog(frame, "Password does not match!");
                }else {
                    User newUser = new User(name, userName, password, gender);

                    try {//Confirm Password Check

                        FileWriter writer = new FileWriter("userdata.txt", true);
                        writer.write(newUser.getName() + "," + newUser.getUserName() + "," + newUser.getPassword() + "," + newUser.getGender() + "\n");
                        writer.close();
                        JOptionPane.showMessageDialog(frame, "Registration Successful!");
                        frame.dispose();
                        new Login();
                        passwordField.setBorder(BorderFactory.createLineBorder(Color.GREEN));
                        confPasswordField.setBorder(BorderFactory.createLineBorder(Color.GREEN));

                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }
                }



//                register();
            } else if (button.getText().equals("Clear")) {
                clearFields();
            }
        }
    }

//    private void register() {
//        String name = nameField.getText();
//        String userName = userNameField.getText();
//        String password = new String(passwordField.getPassword());
//        String confPassword = new String(confPasswordField.getPassword());
//        String gender = (String) genderBox.getSelectedItem();
//
//        // Check for empty fields
//        if (name.isEmpty() || userName.isEmpty() || password.isEmpty()) {
//            JOptionPane.showMessageDialog(frame, "Please fill all fields!");
//            return;
//        }
//
//        // Check for existing userName
//        if (isUserNameExists(userName)) {
//            JOptionPane.showMessageDialog(frame, "User with this userName already exists!");
//            return;
//        }
//
//
//        User newUser = new User(name, userName, password, gender);
//
//        try {//Confirm Password Check
//            if(password==confPassword){
//                FileWriter writer = new FileWriter("userdata.txt", true);
//                writer.write(newUser.getName() + "," + newUser.getUserName() + "," + newUser.getPassword() + "," + newUser.getGender() + "\n");
//                writer.close();
//                JOptionPane.showMessageDialog(frame, "Registration Successful!");
//                frame.dispose();
//                new Login();
//                passwordField.setBorder(BorderFactory.createLineBorder(Color.GREEN));
//                confPasswordField.setBorder(BorderFactory.createLineBorder(Color.GREEN));
//            }else {
//                passwordField.setBorder(BorderFactory.createLineBorder(Color.RED));
//                confPasswordField.setBorder(BorderFactory.createLineBorder(Color.RED));
//
//                confPasswordField.setText("");
//                JOptionPane.showMessageDialog(frame, "Password does not match!");
//            }
//        } catch (IOException ex) {
//            ex.printStackTrace();
//        }
//    }

    private boolean isUserNameExists(String userName) {
        try {
            File file = new File("userdata.txt");
            if (!file.exists()) {
                return false;
            }

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[1].equals(userName)) {
                    reader.close();
                    return true;
                }
            }
            reader.close();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        return false;
    }

    private void clearFields() {
        nameField.setText("");
        userNameField.setText("");
        passwordField.setText("");
        genderBox.setSelectedIndex(0);
    }
}
