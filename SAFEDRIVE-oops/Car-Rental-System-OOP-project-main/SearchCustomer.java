import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class SearchCustomer extends JFrame implements ActionListener {

    private JLabel lID;
    private JTextField IDText;
    private JButton search, back;

    public SearchCustomer() {
        super("Search Customer");

        // Set frame size and properties
        this.setSize(500, 400);
        this.setLocationRelativeTo(null); // Center the window
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());

        // Add light gradient background panel
        LightPanel backgroundPanel = new LightPanel();
        backgroundPanel.setLayout(new GridBagLayout());
        this.setContentPane(backgroundPanel);

        // Create and style components
        lID = new JLabel("Customer ID:");
        lID.setFont(new Font("SansSerif", Font.PLAIN, 16));
        lID.setForeground(Color.DARK_GRAY);

        IDText = new JTextField();
        styleTextField(IDText);

        search = new JButton("Search");
        styleButton(search, new Color(135, 206, 250)); // Light Sky Blue

        back = new JButton("Back");
        styleButton(back, new Color(176, 224, 230)); // Powder Blue

        // Add hover effects
        addHoverEffect(search, new Color(173, 216, 230), new Color(135, 206, 250)); // Light hover
        addHoverEffect(back, new Color(224, 255, 255), new Color(176, 224, 230)); // Light hover

        // Create layout constraints
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Add components to panel
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        backgroundPanel.add(lID, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        backgroundPanel.add(IDText, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        backgroundPanel.add(search, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        backgroundPanel.add(back, gbc);

        // Add action listeners
        search.addActionListener(this);
        back.addActionListener(this);

        // Set frame visibility
        this.setVisible(true);
    }

    // Style TextField
    private void styleTextField(JTextField textField) {
        textField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        textField.setPreferredSize(new Dimension(200, 30));
        textField.setBackground(Color.WHITE);
        textField.setForeground(Color.BLACK);
        textField.setBorder(BorderFactory.createLineBorder(new Color(135, 206, 250), 2)); // Light blue border
    }

    // Style Button
    private void styleButton(JButton button, Color color) {
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setBackground(color);
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(color.darker(), 2)); // Slightly darker border
    }

    // Add Hover Effect to Button
    private void addHoverEffect(JButton button, Color hoverColor, Color defaultColor) {
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(hoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(defaultColor);
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == search) {
            AdminOperations ao = new AdminOperations();
            String ID = IDText.getText();

            // Simulating search operation (replace with actual logic)
            ArrayList<Customer> arr = ao.searchByCustomerID(ID);

            if (arr.size() == 0) {
                JOptionPane.showMessageDialog(this, "No Such ID Found!");
            } else {
                for (Customer customer : arr) {
                    JOptionPane.showMessageDialog(this, customer.toString());
                }
            }
        } else if (e.getSource() == back) {
            this.dispose();
            new Admin(); // Navigate back to Admin page
        }
    }

    // Custom JPanel with a light gradient background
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
        new SearchCustomer();
    }
}
