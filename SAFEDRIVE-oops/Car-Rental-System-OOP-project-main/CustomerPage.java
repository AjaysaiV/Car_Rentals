import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class CustomerPage extends JFrame implements ActionListener {

    private final JButton getProfile, changePassword, showBookings, makeBookings, back;
    private final String ID;

    // Constructor for CustomerPage
    public CustomerPage(String ID) {
        super("Customer Portal");
        this.ID = ID;

        // Set up frame
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(600, 600);
        this.setLocationRelativeTo(null); // Center the window on the screen
        this.getContentPane().setBackground(new Color(173, 216, 230)); // Light Blue background

        // Create a panel with GridLayout for buttons
        JPanel buttonPanel = new JPanel(new GridLayout(5, 1, 10, 20));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));
        buttonPanel.setBackground(new Color(173, 216, 230)); // Light Blue background for button panel

        // Initialize buttons
        makeBookings = new JButton("Make Bookings");
        getProfile = new JButton("Show Profile");
        changePassword = new JButton("Change Password");
        showBookings = new JButton("Show Bookings");
        back = new JButton("Back");

        // Add buttons to the panel
        buttonPanel.add(makeBookings);
        buttonPanel.add(getProfile);
        buttonPanel.add(changePassword);
        buttonPanel.add(showBookings);
        buttonPanel.add(back);

        // Apply styles to buttons
        applyStyles(makeBookings);
        applyStyles(getProfile);
        applyStyles(changePassword);
        applyStyles(showBookings);
        applyStyles(back);

        // Add action listeners to buttons
        makeBookings.addActionListener(this);
        getProfile.addActionListener(this);
        changePassword.addActionListener(this);
        showBookings.addActionListener(this);
        back.addActionListener(this);

        // Add panel to frame
        this.add(buttonPanel);

        // Display the frame
        this.setVisible(true);
    }

    // Method to apply consistent styles to buttons
    private void applyStyles(JButton button) {
        button.setFont(new Font("SansSerif", Font.BOLD, 16));
        button.setForeground(new Color(70, 130, 180)); // Light Steel Blue text color
        button.setBackground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(new Color(70, 130, 180), 2));

        // Add hover effect
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(240, 248, 255)); // Light blue on hover
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(Color.WHITE); // Revert to original white background
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == getProfile) {
            this.dispose();
            new ShowProfile(ID); // Show profile (implementation not shown here)
        } else if (e.getSource() == changePassword) {
            this.dispose();
            new ChangePassword(ID); // Change password (implementation not shown here)
        } else if (e.getSource() == showBookings) {
            this.dispose();
            new ShowBookingsPage(ID); // Open ShowBookingsPage
        } else if (e.getSource() == makeBookings) {
            this.dispose();
            new BookingPage(ID); // Open BookingPage
        } else if (e.getSource() == back) {
            this.dispose();
            new Main(); // Go back to the main page
        }
    }

    public static void main(String[] args) {
        new CustomerPage("12345"); // Example ID
    }
}
