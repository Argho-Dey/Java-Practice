import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class UserDashboard implements ActionListener {
    private JFrame frame;
    private User user;
    private ShoppingCart cart;

    public UserDashboard(User user) {
        this.user = user;
        this.cart = new ShoppingCart();

        frame = new JFrame("User Dashboard");
        frame.setSize(600, 600);
        frame.setLayout(new BorderLayout());

        JLabel welcomeLabel = new JLabel("Welcome to User Dashboard, " + user.getName() + "!");
        welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        frame.add(welcomeLabel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 3));
        JButton profileButton = new JButton("View Profile");
        profileButton.addActionListener(this);
        buttonPanel.add(profileButton);

        JButton updateButton = new JButton("Update Profile");
        updateButton.addActionListener(this);
        buttonPanel.add(updateButton);

        JButton viewPackagesButton = new JButton("View Available Package");
        viewPackageButton.addActionListener(this);
        buttonPanel.add(viewPackageButton);

        frame.add(buttonPanel, BorderLayout.CENTER);

        JButton logoutButton = new JButton("Logout");
        logoutButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Close the current dashboard and go back to login page
                frame.dispose();
                new Login();
            }
        });
        frame.add(logoutButton, BorderLayout.SOUTH);

        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("View Profile")) {
            viewProfile();
        } else if (e.getActionCommand().equals("Update Profile")) {
            updateProfile();
        } else if (e.getActionCommand().equals("View Available Package")) {
            viewAvailablePackage();
        }
    }

    private void viewProfile() {
        JOptionPane.showMessageDialog(frame, "Name: " + user.getName() + "\nEmail: " + user.getEmail() + "\nGender: " + user.getGender(), "User Profile", JOptionPane.PLAIN_MESSAGE);
    }

    private void updateProfile() {
    // Create a new frame for updating profile
    JFrame updateFrame = new JFrame("Update Profile");
    updateFrame.setSize(400, 200);
    updateFrame.setLayout(new BorderLayout());

    // Create panel for fields
    JPanel fieldPanel = new JPanel(new GridLayout(4, 2));
    // Populate fields with existing user information
    JTextField nameField = new JTextField(user.getName());
    JTextField emailField = new JTextField(user.getEmail());
    JTextField passwordField = new JTextField(user.getPassword());
    JTextField genderField = new JTextField(user.getGender());

    // Add labels and fields to the panel
    fieldPanel.add(new JLabel("Name:"));
    fieldPanel.add(nameField);
    fieldPanel.add(new JLabel("Email:"));
    fieldPanel.add(emailField);
    fieldPanel.add(new JLabel("Password:"));
    fieldPanel.add(passwordField);
    fieldPanel.add(new JLabel("Gender:"));
    fieldPanel.add(genderField);

    // Add field panel to the update frame
    updateFrame.add(fieldPanel, BorderLayout.CENTER);

    // Create panel for buttons
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
    // Add update button
    JButton updateButton = new JButton("Update");
    updateButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            // Update user information
            user.setName(nameField.getText());
            user.setEmail(emailField.getText());
            user.setPassword(passwordField.getText());
            user.setGender(genderField.getText());

            // Update userdata.txt
            updateUserDataFile(user);

            // Show confirmation message
            JOptionPane.showMessageDialog(updateFrame, "Profile updated successfully!");
        }
    });
    buttonPanel.add(updateButton);

    // Add logout button
    JButton logoutButton = new JButton("Logout");
    logoutButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            // Close the update frame
            updateFrame.dispose();
        }
    });
    buttonPanel.add(logoutButton);

    // Add button panel to the update frame
    updateFrame.add(buttonPanel, BorderLayout.SOUTH);

    // Display the update frame
    updateFrame.setVisible(true);
    updateFrame.setLocationRelativeTo(null); // Center the frame on screen
	}


    private void updateUserDataFile(User user) {
        try {
            File file = new File("userdata.txt");
            if (!file.exists()) {
                JOptionPane.showMessageDialog(frame, "User data file not found!");
                return;
            }

            BufferedReader reader = new BufferedReader(new FileReader(file));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[1].equals(user.getEmail())) {
                    line = user.getName() + "," + user.getEmail() + "," + user.getPassword() + "," + user.getGender();
                }
                sb.append(line).append("\n");
            }
            reader.close();

            // Write updated data back to the file
            BufferedWriter writer = new BufferedWriter(new FileWriter(file));
            writer.write(sb.toString());
            writer.close();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    private void viewAvailablePackages() {
        try {
            File file = new File("Packages.txt");
            if (!file.exists()) {
                JOptionPane.showMessageDialog(frame, "No Packages available!");
                return;
            }

            BufferedReader reader = new BufferedReader(new FileReader(file));
            Package[] Packages = new Package[10]; // Initial capacity
            int index = 0;
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                Package Package = new Package(parts[0], parts[1], parts[2], Double.parseDouble(parts[3]), Integer.parseInt(parts[4]));
                Packages[index] = Package;
                index++;
            }
            reader.close();

            displayPackages(Packages, index);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    private void displayPackages(Package[] Packages, int size) {
        JPanel panel = new JPanel(new GridLayout(size, 1));
        for (int i = 0; i < size; i++) {
            JButton button = new JButton(Packages[i].getTitle());
            final int index = i;
            button.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    showPackageDetails(Packages[index]);
                }
            });
            panel.add(button);
        }
        JScrollPane scrollPane = new JScrollPane(panel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        JOptionPane.showMessageDialog(frame, scrollPane, "Available Packages", JOptionPane.PLAIN_MESSAGE);
    }

    private void showPackageDetails(Package Package) {
        JOptionPane.showMessageDialog(frame, Package.toString(), "Package Details", JOptionPane.PLAIN_MESSAGE);
        int quantity = Integer.parseInt(JOptionPane.showInputDialog(frame, "Enter quantity:"));
        cart.addItem(Package, quantity);
        addToCartConfirmation(Package, quantity);
    }

    private void addToCartConfirmation(Package Package, int quantity) {
        JOptionPane.showMessageDialog(frame, quantity + " copies of " + Package.getTitle() + " added to cart!", "Add to Cart", JOptionPane.PLAIN_MESSAGE);
    }

    public void processPayment() {
        if (cart.getSize() == 0) {
            JOptionPane.showMessageDialog(frame, "Your cart is empty!", "Payment Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        Payment payment = new Payment(cart.getItems(), cart.getQuantities(), cart.getSize());
        payment.processPayment();
        clearCart();
    }

    private void clearCart() {
        cart = new ShoppingCart();
    }
	 public static void main(String[] args) {
        
                new Dashboard();
				

    }
}

