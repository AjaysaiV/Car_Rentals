import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class Month extends JFrame implements ActionListener {

    private final JButton profiles;
    private final JButton back;

    public Month() {
        super("View All Month Profiles");

        // Set frame properties
        this.setSize(600, 400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null); // Center the window

        // Set gradient background using a custom JPanel
        GradientPanel gradientPanel = new GradientPanel();
        gradientPanel.setLayout(new BoxLayout(gradientPanel, BoxLayout.Y_AXIS));
        this.setContentPane(gradientPanel);

        // Create buttons
        profiles = new JButton("View Profiles");
        back = new JButton("Back");

        // Set button styles (unchanged from original)
        styleButton(profiles);
        styleButton(back);

        // Add buttons with spacing
        gradientPanel.add(Box.createVerticalStrut(50)); // Top margin for first button
        gradientPanel.add(profiles);
        gradientPanel.add(Box.createVerticalStrut(20)); // Space between buttons
        gradientPanel.add(back);
        gradientPanel.add(Box.createVerticalStrut(50)); // Bottom margin for last button

        // Add action listeners
        profiles.addActionListener(this);
        back.addActionListener(this);

        this.setVisible(true); // Make the frame visible
    }

    // Style buttons (keeps original styling)
    private void styleButton(JButton button) {
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(new Color(100, 149, 237)); // SteelBlue background
        button.setForeground(Color.WHITE);
        button.setPreferredSize(new Dimension(200, 50));
        button.setAlignmentX(Component.CENTER_ALIGNMENT); // Center the button
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setMaximumSize(new Dimension(200, 50));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == profiles) {
            AdminOperations ao = new AdminOperations();
            ArrayList<Customer> customers = ao.viewAllProfiles();

            if (customers.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No Data Found");
            } else {
                boolean found = false;
                for (Customer customer : customers) {
                    int daysForRent = Integer.parseInt(customer.getDayForRent());
                    if (daysForRent >= 30) {
                        found = true;
                        String details = customer.toString();
                        JOptionPane.showMessageDialog(null, details, "Customer Details", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
                if (!found) {
                    JOptionPane.showMessageDialog(null, "No profiles found with rent duration of 30 days or more.");
                }
            }
        } else if (e.getSource() == back) {
            this.dispose();
            new Admin(); // Return to Admin page
        }
    }

    // Gradient background panel
    class GradientPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            GradientPaint gradient = new GradientPaint(0, 0, new Color(255, 228, 225), getWidth(), getHeight(), new Color(135, 206, 235)); // Light coral to sky blue
            g2d.setPaint(gradient);
            g2d.fillRect(0, 0, getWidth(), getHeight());
        }
    }

    public static void main(String[] args) {
        new Month();
    }
}
