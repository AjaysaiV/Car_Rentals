import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class ChangePassword extends JFrame implements ActionListener {

    private final JLabel password;
    private final JTextField passwordText;
    private final JButton update, back;
    private final String ID;

    public ChangePassword(String ID) {
        super("Change Password");
        this.ID = ID;

        // Set up frame
        this.setSize(600, 400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null); // Center the window on the screen
        this.setVisible(true);
        this.setLayout(new GridBagLayout()); // Using GridBagLayout for neat placement

        // Set a soft light blue background for the window
        this.getContentPane().setBackground(new Color(173, 216, 230)); // Light blue background

        // Create components
        password = new JLabel("New Password:");
        passwordText = new JTextField(20); // 20 columns width for a reasonable text field size
        update = new JButton("Update");
        back = new JButton("Back");

        // Apply consistent styles to components
        applyStyles();

        // Set GridBagLayout constraints for neat placement
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Padding between components
        gbc.anchor = GridBagConstraints.CENTER;

        // Add components to the frame using GridBagLayout
        gbc.gridx = 0;
        gbc.gridy = 0;
        this.add(password, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        this.add(passwordText, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2; // Make the buttons span across both columns
        this.add(update, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1; // Reset grid width
        this.add(back, gbc);

        // Add action listeners to buttons
        update.addActionListener(this);
        back.addActionListener(this);
    }

    // Method to apply consistent styles to labels, text fields, and buttons
    private void applyStyles() {
        // Set font for the label
        Font labelFont = new Font("Arial", Font.BOLD, 16);
        password.setFont(labelFont);
        password.setForeground(new Color(0, 51, 102)); // Dark blue for label text

        // Set font and style for the text field
        passwordText.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordText.setBackground(Color.WHITE); // White background for text fields
        passwordText.setBorder(BorderFactory.createLineBorder(new Color(135, 206, 250), 2)); // Light blue border

        // Set button styles
        Font buttonFont = new Font("Arial", Font.BOLD, 14);

        // Update button style (light blue with white text)
        update.setFont(buttonFont);
        update.setBackground(new Color(135, 206, 250)); // Light sky blue for update button
        update.setForeground(Color.WHITE);
        update.setBorder(BorderFactory.createLineBorder(new Color(135, 206, 250), 2));
        update.setFocusPainted(false); // Remove focus border
        update.setPreferredSize(new Dimension(120, 35)); // Consistent button size
        update.setOpaque(true);

        // Back button style (light grey with dark text)
        back.setFont(buttonFont);
        back.setBackground(new Color(211, 211, 211)); // Light grey for back button
        back.setForeground(new Color(0, 51, 102)); // Dark blue text for back button
        back.setBorder(BorderFactory.createLineBorder(new Color(173, 216, 230), 2)); // Light blue border
        back.setFocusPainted(false); // Remove focus border
        back.setPreferredSize(new Dimension(120, 35)); // Same size as update button
        back.setOpaque(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == update) {
            String newPassword = passwordText.getText();
            CustomerOperations ho = new CustomerOperations();
            boolean updated = ho.changePassword(ID, newPassword);

            if (updated) {
                JOptionPane.showMessageDialog(null, "Password Updated");
            } else {
                JOptionPane.showMessageDialog(null, "Password Not Updated");
            }
        } else if (e.getSource() == back) {
            this.dispose();
            new CustomerPage(ID); // Go back to the CustomerPage
        }
    }

    public static void main(String[] args) {
        new ChangePassword("1234"); // Example ID for testing
    }
}
