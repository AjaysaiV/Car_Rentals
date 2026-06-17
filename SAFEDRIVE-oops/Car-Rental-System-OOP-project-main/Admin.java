import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Admin extends JFrame implements ActionListener {
    private JButton addCustomer, readAllCustomers, searchCustomer, updateCustomer, deleteCustomer, ShowPasswords, monthButton, back;

    public Admin() {
        super("Admin Screen");

        // Set frame properties
        this.setSize(500, 500);
        this.setLocationRelativeTo(null); // Center the window
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());

        // Add gradient background panel
        LightPanel backgroundPanel = new LightPanel();
        backgroundPanel.setLayout(new GridLayout(8, 1, 10, 10)); // 8 rows, 1 column, vertical spacing
        backgroundPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // Padding around buttons
        this.setContentPane(backgroundPanel);

        // Initialize buttons
        addCustomer = new JButton("Add Profile");
        readAllCustomers = new JButton("View All Customers");
        searchCustomer = new JButton("Search Info");
        updateCustomer = new JButton("Update Info");
        deleteCustomer = new JButton("Delete Profile");
        ShowPasswords = new JButton("Get Passwords");
        monthButton = new JButton("More than Month");
        back = new JButton("Back");

        // Style buttons
        setButtonStyle(addCustomer);
        setButtonStyle(readAllCustomers);
        setButtonStyle(searchCustomer);
        setButtonStyle(updateCustomer);
        setButtonStyle(deleteCustomer);
        setButtonStyle(ShowPasswords);
        setButtonStyle(monthButton);
        setButtonStyle(back);

        // Add buttons to the background panel
        backgroundPanel.add(addCustomer);
        backgroundPanel.add(readAllCustomers);
        backgroundPanel.add(searchCustomer);
        backgroundPanel.add(updateCustomer);
        backgroundPanel.add(deleteCustomer);
        backgroundPanel.add(ShowPasswords);
        backgroundPanel.add(monthButton);
        backgroundPanel.add(back);

        // Add action listeners
        addCustomer.addActionListener(this);
        readAllCustomers.addActionListener(this);
        searchCustomer.addActionListener(this);
        updateCustomer.addActionListener(this);
        deleteCustomer.addActionListener(this);
        ShowPasswords.addActionListener(this);
        monthButton.addActionListener(this);
        back.addActionListener(this);

        // Set frame visibility
        this.setVisible(true);
    }

    // Helper method to style buttons consistently
    private void setButtonStyle(JButton button) {
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setBackground(new Color(173, 216, 230)); // Light hover color (previous normal color)
        button.setForeground(Color.BLACK); // Black text for contrast
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(new Color(135, 206, 250), 2)); // Border
        button.setPreferredSize(new Dimension(150, 40)); // Reduced button size

        // Add hover effect to buttons
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(135, 206, 250)); // Previous normal color (now hover)
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(173, 216, 230)); // Return to default (previous hover color)
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addCustomer) {
            this.dispose();
            new AddCustomer();
        } else if (e.getSource() == readAllCustomers) {
            this.dispose();
            new Display();
        } else if (e.getSource() == searchCustomer) {
            this.dispose();
            new SearchCustomer();
        } else if (e.getSource() == updateCustomer) {
            this.dispose();
            new UpdateCustomer();
        } else if (e.getSource() == deleteCustomer) {
            this.dispose();
            new DeleteCustomer();
        } else if (e.getSource() == ShowPasswords) {
            this.dispose();
            new ShowPassword();
        } else if (e.getSource() == monthButton) {
            this.dispose();
            new Month();
        } else if (e.getSource() == back) {
            this.dispose();
            new Main();
        }
    }

    // Custom JPanel with gradient background
    class LightPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            GradientPaint gradient = new GradientPaint(0, 0, new Color(240, 248, 255), getWidth(), getHeight(), new Color(176, 224, 230)); // AliceBlue to Powder Blue
            g2d.setPaint(gradient);
            g2d.fillRect(0, 0, getWidth(), getHeight());
        }
    }

    public static void main(String[] args) {
        new Admin();
    }
}
