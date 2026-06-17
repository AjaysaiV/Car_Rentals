import java.awt.Color;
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

public class AdminLogin extends JFrame implements ActionListener {
    private JLabel Username, Password;
    private JTextField UsernameText;
    private JPasswordField passwordText;
    private JButton LoginButton, backButton;

    public AdminLogin() {
        super("Admin Login");
        this.setSize(600, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new GridBagLayout());

        // Set background color to a soft light blue theme
        getContentPane().setBackground(new Color(173, 216, 230)); // Light blue background

        // Create and style components
        Username = new JLabel("Username:");
        Password = new JLabel("Password:");

        UsernameText = new JTextField();
        passwordText = new JPasswordField();

        LoginButton = new JButton("Login");
        backButton = new JButton("Back");

        // Set custom fonts for labels and buttons
        Username.setFont(new Font("Arial", Font.BOLD, 16));
        Password.setFont(new Font("Arial", Font.BOLD, 16));
        Username.setForeground(new Color(25, 25, 112)); // Dark blue for text
        Password.setForeground(new Color(25, 25, 112)); // Dark blue for text

        UsernameText.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordText.setFont(new Font("Arial", Font.PLAIN, 14));

        // Set smaller button font
        LoginButton.setFont(new Font("Arial", Font.BOLD, 14));
        backButton.setFont(new Font("Arial", Font.BOLD, 14));

        // Set button colors with a blue gradient and white text
        LoginButton.setBackground(new Color(70, 130, 180)); // SteelBlue color for Login button
        LoginButton.setForeground(Color.WHITE);
        backButton.setBackground(new Color(100, 149, 237)); // CornflowerBlue for Back button
        backButton.setForeground(Color.WHITE);

        // Hover effect for buttons
        LoginButton.setRolloverEnabled(true);
        backButton.setRolloverEnabled(true);

        // Set rounded corners for buttons and borders
        LoginButton.setBorder(new LineBorder(Color.BLACK, 3, true)); // DodgerBlue border
        backButton.setBorder(new LineBorder(Color.BLACK, 3, true)); // DodgerBlue border

        // Set focus, tooltips and sizes
        LoginButton.setFocusPainted(false);
        backButton.setFocusPainted(false);
        LoginButton.setToolTipText("Click to log in as Admin");
        backButton.setToolTipText("Click to go back");

        UsernameText.setPreferredSize(new java.awt.Dimension(180, 30));
        passwordText.setPreferredSize(new java.awt.Dimension(180, 30));
        LoginButton.setPreferredSize(new java.awt.Dimension(120, 35));
        backButton.setPreferredSize(new java.awt.Dimension(120, 35));

        // Create a GridBagLayout constraints object for positioning
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.CENTER;

        // Positioning and adding components with GridBagLayout
        gbc.gridx = 0;
        gbc.gridy = 0;
        this.add(Username, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        this.add(UsernameText, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        this.add(Password, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        this.add(passwordText, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        this.add(LoginButton, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        this.add(backButton, gbc);

        // Action listeners for buttons
        LoginButton.addActionListener(this);
        backButton.addActionListener(this);

        // Set visibility
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == LoginButton) {
            String username = UsernameText.getText();
            String password = new String(passwordText.getPassword());

            if (username.equalsIgnoreCase("admin@06") && password.equals("0607")) {
                JOptionPane.showMessageDialog(null, "Login Successful");
                dispose();
                new Admin(); // Redirect to the Admin page
            } else {
                JOptionPane.showMessageDialog(null, "Login Failed. Invalid Username or Password");
                passwordText.setText(""); // Optionally clear the password field after failed attempt
            }
        } else if (e.getSource() == backButton) {
            dispose();
            new Main(); // Go back to the main page
        }
    }

    public static void main(String[] args) {
        new AdminLogin();
    }
}
