import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Main extends JFrame implements ActionListener {
    private final JLabel heading, logo;
    private final JButton adminButton, customerButton;
    private final JPanel footer;

    public Main() {
        super("Car Rental System");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Custom JPanel with background image and light green color
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon backgroundImage = new ImageIcon("C:\\Users\\SRI PRIYA\\OneDrive\\Desktop\\SAFEDRIVE-oops\\Car-Rental-System-OOP-project-main\\resources\\image.png"); // Replace with your image path
                g.drawImage(backgroundImage.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        backgroundPanel.setLayout(null); // Use absolute positioning
        setContentPane(backgroundPanel); // Set custom panel as the content pane

        // Logo
        logo = new JLabel(new ImageIcon("path/to/logo.png")); // Replace with your logo path
        logo.setBounds(180, 10, 120, 120);
        backgroundPanel.add(logo);

        // Heading (set text color to white)
        heading = new JLabel("Welcome to Car Rentals");
        heading.setBounds(100, 130, 300, 50);
        heading.setFont(new Font("Serif", Font.BOLD, 29));
        heading.setForeground(Color.WHITE); // Set text color to white
        backgroundPanel.add(heading);

        // Admin button (set text color to white and button background to dark grey)
        adminButton = new JButton("Admin");
        adminButton.setBounds(75, 200, 350, 80); // Adjusted position to be below the heading
        adminButton.setFont(new Font("SansSerif", Font.BOLD, 18));
        adminButton.setBackground(new Color(54, 69, 79)); // Dark grey
        adminButton.setForeground(Color.WHITE); // White text
        adminButton.setFocusPainted(false);
        adminButton.setBorder(null); // Remove the border
        adminButton.setToolTipText("Click here for admin login");
        backgroundPanel.add(adminButton);

        // Hover effect for Admin button
        adminButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                adminButton.setBackground(new Color(54, 69, 79)); // Lighter grey
            }
            
            

            @Override
            public void mouseExited(MouseEvent e) {
                adminButton.setBackground(new Color(54, 69, 79)); // Dark grey
            }
        });

        // Customer button (set text color to white and button background to light grey)
        customerButton = new JButton("Customer");
        customerButton.setBounds(75, 300, 350, 80); // Adjusted position to be below Admin button
        customerButton.setFont(new Font("SansSerif", Font.BOLD, 18));
        customerButton.setBackground(new Color(54, 69, 79)); // Lighter grey
        customerButton.setForeground(Color.WHITE); // White text
        customerButton.setFocusPainted(false);
        customerButton.setBorder(null); // Remove the border
        customerButton.setToolTipText("Click here for customer login");
        backgroundPanel.add(customerButton);

        // Hover effect for Customer button
        customerButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                customerButton.setBackground(new Color(54, 69, 79)); // Dark grey
            }

            @Override
            public void mouseExited(MouseEvent e) {
                customerButton.setBackground(new Color(72, 84, 96)); // Lighter grey
            }
        });

        // Footer (set text color to white)
        footer = new JPanel();
        footer.setBounds(0, 520, 500, 40);
        footer.setBackground(new Color(54, 69, 79)); // Dark grey
        JLabel footerText = new JLabel("© 2024 Car Rentals | All Rights Reserved");
        footerText.setFont(new Font("SansSerif", Font.PLAIN, 12));
        footerText.setForeground(Color.WHITE); // White text
        footer.add(footerText);
        backgroundPanel.add(footer);

        // Add action listeners
        adminButton.addActionListener(this);
        customerButton.addActionListener(this);

        setVisible(true);
    }

    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == adminButton) {
            new AdminLogin(); // Redirect to AdminLogin
        } else if (e.getSource() == customerButton) {
            new CustomerLogin(); // Redirect to CustomerLogin
        }
    }

    public static void main(String[] args) {
        new Main();
    }
}
