import java.awt.Color;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class ShowProfile extends JFrame implements ActionListener {

    private JButton profileInfo, back;
    private String ID;

    public ShowProfile(String ID) {
        super("Profile");
        this.ID = ID;
        this.setSize(500, 400);
        this.setLocationRelativeTo(null); // Center the window
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set background panel with gradient
        LightPanel backgroundPanel = new LightPanel();
        backgroundPanel.setLayout(new GridBagLayout());
        this.setContentPane(backgroundPanel);

        // Buttons
        profileInfo = new JButton("View Profile");
        back = new JButton("Back");

        // Style buttons
        styleButton(profileInfo, new Color(135, 206, 250)); // Light Sky Blue
        styleButton(back, new Color(176, 224, 230)); // Powder Blue

        // Layout manager
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2; // Button takes up two columns
        backgroundPanel.add(profileInfo, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        backgroundPanel.add(back, gbc);

        // Add action listeners
        profileInfo.addActionListener(this);
        back.addActionListener(this);

        // Make frame visible
        this.setVisible(true);
    }

    // Style button
    private void styleButton(JButton button, Color color) {
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(color.darker(), 2)); // Slightly darker border
        button.setPreferredSize(new java.awt.Dimension(150, 40)); // Set button size
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == back) {
            this.dispose();
            new CustomerPage(ID); // Go back to the previous page
        } else if (e.getSource() == profileInfo) {
            // Fetch profile info (replace with your own logic)
            CustomerOperations h = new CustomerOperations();
            String profile = h.getProfileInfo(ID);
            JOptionPane.showMessageDialog(null, profile);
        }
    }

    // Custom JPanel with a light gradient background
    class LightPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            GradientPaint gradient = new GradientPaint(0, 0, new Color(240, 248, 255), getWidth(), getHeight(), new Color(176, 224, 230)); // AliceBlue to PowderBlue
            g2d.setPaint(gradient);
            g2d.fillRect(0, 0, getWidth(), getHeight());
        }
    }

    public static void main(String[] args) {
        new ShowProfile("12345"); // Example ID
    }
}
