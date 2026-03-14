class UserDashboard {
        private JFrame frame;
        private JTable serviceTable;
        private DefaultTableModel serviceModel;
        private JButton addToCartButton, viewCartButton, logoutButton;
        private DefaultListModel<String> cartModel;
        private JList<String> cartList;
        private JFrame cartFrame;

        public UserDashboard() {
            frame = new JFrame("User Dashboard - Services");
            frame.setSize(500, 400);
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
            addToCartButton.setBounds(100, 220, 150, 30);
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
            viewCartButton.setBounds(250, 220, 150, 30);
            viewCartButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    showCart();
                }
            });
            frame.add(viewCartButton);

            logoutButton = new JButton("Log Out");
            logoutButton.setBounds(180, 270, 150, 30);
            logoutButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    frame.dispose();
                    new ISPSystem();
                }
            });
            frame.add(logoutButton);

            cartModel = new DefaultListModel<>();
            cartList = new JList<>(cartModel);

            frame.setVisible(true);
        }

        private void showCart() {
            cartFrame = new JFrame("Cart");
            cartFrame.setSize(300, 300);
            cartFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            JScrollPane cartScrollPane = new JScrollPane(cartList);
            cartScrollPane.setBounds(30, 30, 200, 200);
            cartFrame.add(cartScrollPane);

            cartFrame.setVisible(true);
        }
    }
    class Registration {
        private JFrame f;
        private JLabel l1, l2, l3, l4;
        private JTextField t1, t2;
        private JPasswordField p1, p2;
        private JButton b1, b2;
    