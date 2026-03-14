import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class ISPSystem implements ActionListener {
    private JLabel l1, l2, l3;
    private JFrame f;
    private JButton b1, b2;
    private JTextField t1;
    private JPasswordField p;
    private ImageIcon backgroundImage;

    public ISPSystem() {
        f = new JFrame("Internet Service Provider System");

        backgroundImage = new ImageIcon("background.jpg");

        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g); 
                g.drawImage(backgroundImage.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };

        backgroundPanel.setLayout(null); 

        l1 = new JLabel("User ID:  ");
        l2 = new JLabel("Password: "); 
        l3 = new JLabel("ABHK Internet Service");

        b1 = new JButton("Log in");
        b2 = new JButton("Register");

        t1 = new JTextField();
        p = new JPasswordField();

        l1.setBounds(50, 140, 100, 30);
        l2.setBounds(50, 190, 100, 30);
        l3.setBounds(125, 70, 450, 40);
        t1.setBounds(120, 140, 180, 30);
        p.setBounds(120, 190, 180, 30);
        b1.setBounds(90, 300, 100, 40);
        b2.setBounds(210, 300, 120, 40);

        l1.setForeground(Color.WHITE);
        l2.setForeground(Color.WHITE);
        l3.setForeground(Color.WHITE);

        b1.setBackground(Color.WHITE);
        b1.setForeground(Color.BLUE);
        b2.setBackground(Color.WHITE);
        b2.setForeground(Color.RED);

        l3.setFont(new Font("Serif", Font.BOLD, 18));
        b1.setFont(new Font("Arial", Font.BOLD, 14));
        b2.setFont(new Font("Arial", Font.BOLD, 14));

        b1.addActionListener(this);
        b2.addActionListener(this);

        backgroundPanel.add(l1);
        backgroundPanel.add(l2);
        backgroundPanel.add(l3);
        backgroundPanel.add(t1);
        backgroundPanel.add(p);
        backgroundPanel.add(b1);
        backgroundPanel.add(b2);

        f.setContentPane(backgroundPanel);
        f.setSize(400, 400);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {  
            String userId = t1.getText();
            String password = new String(p.getPassword());
            
            if (isValidUser(userId, password)) {
                if (userId.equals("admin") && password.equals("admin123")) {
                    f.dispose();
                    new AdminPanel();
                } else {
                    f.dispose();
                    new UserDashboard();
                }
            } else {
                JOptionPane.showMessageDialog(f, "Invalid Username or Password.");
            }
        } else if (e.getSource() == b2) { 
            new Registration();
            f.dispose();
        }
    }

    private boolean isValidUser(String userName, String password) {
        if (userName.equals("admin") && password.equals("admin123")) {
            return true;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader("userdata.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] userDetails = line.split(",");
                if (userDetails[1].equals(userName) && userDetails[2].equals(password)) {
                    return true;
                }
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        return false;
    }

    class AdminPanel {
        private JFrame adminFrame;
        private JTable table;
        private JButton addButton, editButton, removeButton, logoutButton;
        private DefaultTableModel tableModel;
        private ImageIcon backgroundImage;

        public AdminPanel() {
            backgroundImage = new ImageIcon("admin_panel.png");

            adminFrame = new JFrame("Admin Panel - Manage WiFi Customers");

            JPanel backgroundPanel = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    g.drawImage(backgroundImage.getImage(), 0, 0, getWidth(), getHeight(), this);
                }
            };
            
            backgroundPanel.setLayout(null); 

            String[] columns = { "Customer ID", "Customer Name", "Plan" };

            String[][] data = {
                { "1", "John Doe", "Basic Plan" },
                { "2", "Jane Smith", "Premium Plan" },
                { "3", "Alice Johnson", "Basic Plan" }
            };

            tableModel = new DefaultTableModel(data, columns);
            table = new JTable(tableModel);
            JScrollPane scrollPane = new JScrollPane(table);

            addButton = new JButton("Add Customer");
            editButton = new JButton("Edit Customer");
            removeButton = new JButton("Remove Customer");
            logoutButton = new JButton("Log Out");

            scrollPane.setBounds(30, 30, 400, 200);
            addButton.setBounds(30, 250, 130, 30);
            editButton.setBounds(180, 250, 130, 30);
            removeButton.setBounds(330, 250, 140, 30);
            logoutButton.setBounds(180, 300, 130, 30);

            addButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    tableModel.addRow(new Object[] { "4", "New Customer", "Basic Plan" });
                }
            });

            editButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    if (table.getSelectedRow() != -1) {
                        tableModel.setValueAt("Updated Customer", table.getSelectedRow(), 1);
                    } else {
                        JOptionPane.showMessageDialog(adminFrame, "Please select a customer to edit.");
                    }
                }
            });

            removeButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    if (table.getSelectedRow() != -1) {
                        tableModel.removeRow(table.getSelectedRow());
                    } else {
                        JOptionPane.showMessageDialog(adminFrame, "Please select a customer to remove.");
                    }
                }
            });

            logoutButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    adminFrame.dispose(); 
                    new ISPSystem(); 
                }
            });

            backgroundPanel.add(scrollPane);
            backgroundPanel.add(addButton);
            backgroundPanel.add(editButton);
            backgroundPanel.add(removeButton);
            backgroundPanel.add(logoutButton);

            adminFrame.setContentPane(backgroundPanel); 
            adminFrame.setSize(500, 400);
            adminFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            adminFrame.setVisible(true);
        }
    }

    class UserDashboard {
        private JFrame frame;
        private JTable serviceTable;
        private DefaultTableModel serviceModel;
        private JButton addToCartButton, viewCartButton;
        private DefaultListModel<String> cartModel;
        private JList<String> cartList;
        private JFrame cartFrame;

        public UserDashboard() {
            frame = new JFrame("User Dashboard - Services");
            frame.setSize(600, 400);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(null);

            String[] columns = { "Service ID", "Service Name", "Price" };
            String[][] services = {
                { "1", "Basic Internet Plan", "$30/month" },
                { "2", "Premium Internet Plan", "$50/month" },
                { "3", "Streaming Add-on", "$10/month" }
            };

            serviceModel = new DefaultTableModel(services, columns);
            serviceTable = new JTable(serviceModel);
            JScrollPane scrollPane = new JScrollPane(serviceTable);

            scrollPane.setBounds(50, 50, 400, 150);
            frame.add(scrollPane);

            addToCartButton = new JButton("Add to Cart");
            addToCartButton.setBounds(50, 220, 150, 30);
            addToCartButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    int selectedRow = serviceTable.getSelectedRow();
                    if (selectedRow != -1) {
                        String service = (String) serviceModel.getValueAt(selectedRow, 1);
                        cartModel.addElement(service);
                    } else {
                        JOptionPane.showMessageDialog(frame, "Please select a service to add to cart.");
                    }
                }
            });
            frame.add(addToCartButton);

            viewCartButton = new JButton("View Cart");
            viewCartButton.setBounds(220, 220, 150, 30);
            viewCartButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    showCart();
                }
            });
            frame.add(viewCartButton);

            cartModel = new DefaultListModel<>();
            cartList = new JList<>(cartModel);

            frame.setVisible(true);
        }

        private void showCart() {
            cartFrame = new JFrame("Shopping Cart");
            cartFrame.setSize(300, 300);
            cartFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            cartFrame.setLayout(null);

            JScrollPane cartScrollPane = new JScrollPane(cartList);
            cartScrollPane.setBounds(20, 20, 240, 180);
            cartFrame.add(cartScrollPane);

            JButton checkoutButton = new JButton("Checkout");
            checkoutButton.setBounds(80, 220, 120, 30);
            checkoutButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    JOptionPane.showMessageDialog(cartFrame, "Thank you for your purchase!");
                    cartFrame.dispose();
                }
            });
            cartFrame.add(checkoutButton);

            cartFrame.setVisible(true);
        }
    }

    class Registration implements ActionListener {
        private JFrame frame;
        private JTextField nameField, userNameField;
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

            JLabel userNameLabel = new JLabel("Username:");
            userNameLabel.setBounds(50, 100, 100, 30);
            userNameLabel.setForeground(Color.WHITE);
            backgroundPanel.add(userNameLabel);

            userNameField = new JTextField();
            userNameField.setBounds(200, 100, 200, 30);
            backgroundPanel.add(userNameField);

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
            String userName = userNameField.getText();
            String password = new String(passwordField.getPassword());
            String confirmPassword = new String(confPasswordField.getPassword());
            String gender = (String) genderBox.getSelectedItem();

            if (name.isEmpty() || userName.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please fill in all fields.");
                return;
            }

            if (!password.equals(confirmPassword)) {
                JOptionPane.showMessageDialog(frame, "Passwords do not match.");
                return;
            }

            try (BufferedWriter writer = new BufferedWriter(new FileWriter("userdata.txt", true))) {
                writer.write(name + "," + userName + "," + password + "," + gender);
                writer.newLine();
                JOptionPane.showMessageDialog(frame, "Registration successful!");
                frame.dispose();
                new ISPSystem(); 
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }
}
