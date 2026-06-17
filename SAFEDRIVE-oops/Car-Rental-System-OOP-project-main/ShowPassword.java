import java.awt.Color;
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

public class ShowPassword extends JFrame implements ActionListener {

    private JLabel ID;
    private JTextField IDTextField;
    private JButton search, back;

    public ShowPassword() {

        this.setSize(600, 400); // Adjusted the size for a neat layout
        this.setForeground(Color.BLACK);
        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new GridBagLayout()); // Use GridBagLayout for better control over component placement

        // Set background color of the frame to light blue
        getContentPane().setBackground(new Color(173, 216, 230)); // Light blue background

        // Create and style components
        ID = new JLabel("Customer ID:");
        ID.setFont(new Font("Arial", Font.BOLD, 16));
        ID.setForeground(new Color(0, 51, 102)); // Dark blue for label text

        IDTextField = new JTextField();
        IDTextField.setFont(new Font("Arial", Font.PLAIN, 14));
        IDTextField.setBackground(Color.WHITE); // White background for text field
        IDTextField.setForeground(new Color(0, 51, 102)); // Dark blue text for text field
        IDTextField.setBorder(BorderFactory.createLineBorder(new Color(173, 216, 230), 1)); // Border matching the background color
        IDTextField.setPreferredSize(new java.awt.Dimension(250, 35)); // Increased size for the text field

        search = new JButton("Search");
        search.setFont(new Font("Arial", Font.BOLD, 14));
        search.setBackground(new Color(135, 206, 250)); // Light sky blue for search button
        search.setForeground(Color.BLACK); // White text for search button
        search.setBorder(BorderFactory.createLineBorder(new Color(135, 206, 250), 1)); // Light border
        search.setFocusPainted(false);
        search.setPreferredSize(new java.awt.Dimension(100, 35)); // Smaller button size

        back = new JButton("Back");
        back.setFont(new Font("Arial", Font.BOLD, 14));
        back.setBackground(new Color(135, 206, 250)); // Light sky blue for back button
        back.setForeground(Color.BLACK); // White text for back button
        back.setBorder(BorderFactory.createLineBorder(new Color(135, 206, 250), 1)); // Light border
        back.setFocusPainted(false);
        back.setPreferredSize(new java.awt.Dimension(100, 35)); // Smaller button size

        // Create a GridBagLayout constraints object for positioning
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15); // Add space between components
        gbc.anchor = GridBagConstraints.CENTER;

        // Positioning and adding components with GridBagLayout
        gbc.gridx = 0;
        gbc.gridy = 0;
        this.add(ID, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        this.add(IDTextField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        this.add(search, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        this.add(back, gbc);

        // Action listeners for buttons
        search.addActionListener(this);
        back.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == search) {
            AdminOperations ao = new AdminOperations();
            String ID = IDTextField.getText();
            String details = ao.getPass(ID); // Fetch the password using the given ID

            // Display password details (can be customized to show more)
            JOptionPane.showMessageDialog(null, details);
        } else if (e.getSource() == back) {
            this.dispose();
            new Admin(); // Return to the Admin page
        }
    }

    public static void main(String[] args) {
        new ShowPassword();
    }
}
