import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class CarOwnerSwing extends JFrame {
    
    public CarOwnerSwing() {
        setTitle("Car Owner Details");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Set a clean and centered layout
        setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20)); // Center components, with space between them

        // Create Labels and Text Fields
        JLabel lFirstName = new JLabel("First Name:");
        JTextField tFirstName = new JTextField(20);  // Adjust width to fit well
        JLabel lLastName = new JLabel("Last Name:");
        JTextField tLastName = new JTextField(20);  // Adjust width to fit well
        JLabel lBalance = new JLabel("Balance:");
        JTextField tBalance = new JTextField(20);  // Adjust width to fit well

        // Create Buttons
        JButton btnSave = new JButton("Save");

        // Set grey background color for the frame and components
        getContentPane().setBackground(new Color(240, 240, 240)); // Light grey background
        tFirstName.setBackground(Color.WHITE); // White background for text field
        tLastName.setBackground(Color.WHITE); // White background for text field
        tBalance.setBackground(Color.WHITE); // White background for text field
        btnSave.setBackground(new Color(70, 130, 180)); // Steel blue button
        btnSave.setForeground(Color.WHITE); // White text on button
        btnSave.setFont(new Font("Arial", Font.BOLD, 14)); // Button text font
        btnSave.setFocusPainted(false); // Remove focus border on click

        // Set label fonts and colors
        lFirstName.setFont(new Font("Arial", Font.BOLD, 14));
        lFirstName.setForeground(new Color(54, 69, 79));  // Dark blue for labels
        lLastName.setFont(new Font("Arial", Font.BOLD, 14));
        lLastName.setForeground(new Color(54, 69, 79));
        lBalance.setFont(new Font("Arial", Font.BOLD, 14));
        lBalance.setForeground(new Color(54, 69, 79));

        // Center align text fields
        tFirstName.setHorizontalAlignment(JTextField.CENTER);
        tLastName.setHorizontalAlignment(JTextField.CENTER);
        tBalance.setHorizontalAlignment(JTextField.CENTER);

        // Add components to the frame
        add(lFirstName);
        add(tFirstName);
        add(lLastName);
        add(tLastName);
        add(lBalance);
        add(tBalance);
        add(btnSave);

        setVisible(true);
    }

    public static void main(String[] args) {
        new CarOwnerSwing();
    }
}
