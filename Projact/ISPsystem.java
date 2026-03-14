import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ISPsystem {
    private JLabel l1, l2, l3;
    private JFrame f;
    private JButton b1, b2;
    private JTextField t1;
    private JPasswordField p;
    private ImageIcon backgroundImage;

    public ISPsystem() {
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
  }