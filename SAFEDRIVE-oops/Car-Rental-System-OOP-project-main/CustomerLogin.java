import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;

public class CustomerLogin extends JFrame implements ActionListener {

    private final JLabel CustomerID, Password;
    private final JTextField CustomerIDText;
    private final JPasswordField passwordText; // Changed from JTextField to JPasswordField
    private final JButton LoginButton, backButton, forgotPassword;

    public CustomerLogin() {
        super("Customer Login");
        this.setSize(600, 400);  // Adjusted window size for better fit
        this.setForeground(Color.BLACK);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null); // Center the window on the screen
        this.setLayout(new GridBagLayout());

        // Set a light blue background
        this.getContentPane().setBackground(new Color(173, 216, 230));  // Light Blue background

        // Create components
        CustomerID = new JLabel("Customer ID");
        Password = new JLabel("Password");
        CustomerIDText = new JTextField();
        passwordText = new JPasswordField(); // Use JPasswordField for password
        LoginButton = new JButton("Login");
        forgotPassword = new JButton("Forgot Password?");
        backButton = new JButton("Back");

        // Apply blue theme styles
        applyStyles();

        // Set GridBagLayout constraints for proper alignment and spacing
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Reduced padding for a tighter layout
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.gridwidth = 1; // Each component takes one grid space

        // Add components with GridBagLayout
        gbc.gridx = 0;
        gbc.gridy = 0;
        this.add(CustomerID, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        this.add(CustomerIDText, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        this.add(Password, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        this.add(passwordText, gbc);

        // Move LoginButton to a new row and center it
        gbc.gridx = 0; // Centering in first column
        gbc.gridy = 2;
        gbc.gridwidth = 2; // Make LoginButton span both columns
        this.add(LoginButton, gbc);

        // Add Forgot Password button in the second row, left-aligned
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1; // Reset gridwidth
        this.add(forgotPassword, gbc);

        // Add Back button in the last row, centered
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2; // Make the Back button span across both columns
        this.add(backButton, gbc);

        // Action listeners for buttons
        LoginButton.addActionListener(this);
        backButton.addActionListener(this);
        forgotPassword.addActionListener(this);

        // Make frame visible
        this.setVisible(true);
    }

    // Apply blue theme styles to all components
    private void applyStyles() {
        // Apply styles to the labels
        Font labelFont = new Font("Arial", Font.BOLD, 16);
        CustomerID.setFont(labelFont);
        CustomerID.setForeground(new Color(0, 51, 102)); // Dark Blue for labels
        Password.setFont(labelFont);
        Password.setForeground(new Color(0, 51, 102)); // Dark Blue for labels

        // Apply styles to the text fields
        Font fieldFont = new Font("Arial", Font.PLAIN, 14);
        CustomerIDText.setFont(fieldFont);
        CustomerIDText.setPreferredSize(new Dimension(180, 30)); // Smaller text field size
        CustomerIDText.setBackground(Color.WHITE); // White background for text fields
        CustomerIDText.setBorder(new LineBorder(new Color(173, 216, 230), 2)); // Light blue border for text fields
        passwordText.setFont(fieldFont);
        passwordText.setPreferredSize(new Dimension(180, 30)); // Smaller text field size
        passwordText.setBackground(Color.WHITE); // White background for text fields
        passwordText.setBorder(new LineBorder(new Color(173, 216, 230), 2)); // Light blue border for text fields

        // Apply styles to the buttons
        Font buttonFont = new Font("Arial", Font.BOLD, 14);

        // Login button (light blue background with white text)
        LoginButton.setFont(buttonFont);
        LoginButton.setBackground(new Color(135, 206, 250)); // Light Sky Blue for Login button
        LoginButton.setForeground(Color.WHITE);
        LoginButton.setBorder(new LineBorder(new Color(135, 206, 250), 2)); // Matching border color
        LoginButton.setFocusPainted(false); // Remove focus border
        LoginButton.setPreferredSize(new Dimension(120, 35)); // Reduced button size
        LoginButton.setOpaque(true);

        // Back button (light grey background with dark text)
        backButton.setFont(buttonFont);
        backButton.setBackground(new Color(211, 211, 211)); // Light Grey for Back button
        backButton.setForeground(new Color(0, 51, 102)); // Dark Blue text
        backButton.setBorder(new LineBorder(new Color(173, 216, 230), 2)); // Matching border color
        backButton.setFocusPainted(false); // Remove focus border
        backButton.setPreferredSize(new Dimension(120, 35)); // Reduced button size
        backButton.setOpaque(true);

        // Forgot password button (slightly darker grey background with dark text)
        forgotPassword.setFont(buttonFont);
        forgotPassword.setBackground(new Color(192, 192, 192)); // Silver for Forgot Password button
        forgotPassword.setForeground(new Color(0, 51, 102)); // Dark Blue text
        forgotPassword.setBorder(new LineBorder(new Color(173, 216, 230), 2)); // Matching border color
        forgotPassword.setPreferredSize(new Dimension(140, 30)); // Slightly reduced button size
        forgotPassword.setFocusPainted(false); // Remove focus border
        forgotPassword.setOpaque(true);
    }

    @Override
public void actionPerformed(ActionEvent e) {
    if (e.getSource() == LoginButton) {
        String CustomerID = CustomerIDText.getText();
        String password = new String(passwordText.getPassword()); // Get password as a string

        // Check if the entered credentials match the predefined values
        if (CustomerID.equals("1234") && password.equals("0607")) {
            JOptionPane.showMessageDialog(null, "Login Successful");
            this.dispose();  // Close the login window

            // Open the CustomerPage and pass the CustomerID
            new CustomerPage(CustomerID); // Pass CustomerID to the CustomerPage
        } else {
            JOptionPane.showMessageDialog(null, "Login Failed. Try Again!");
        }
    } else if (e.getSource() == backButton) {
        this.dispose();
        new Main();  // Back to the main page (assuming Main class is defined)
    } else if (e.getSource() == forgotPassword) {
        // Handle forgot password logic (optional)
        JOptionPane.showMessageDialog(null, "Password recovery option.");
    }
}
}
