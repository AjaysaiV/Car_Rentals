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
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class DeleteCustomer extends JFrame implements ActionListener {

    private final JLabel titleLabel, IDLabel;
    private final JTextField IDTextField;
    private final JButton deleteButton, backButton;

    public DeleteCustomer() {
        super("Delete Customer");

        // Set up frame properties
        this.setSize(500, 400);
        this.setLocationRelativeTo(null); // Center the window
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());

        // Add light background panel
        LightPanel backgroundPanel = new LightPanel();
        backgroundPanel.setLayout(new GridBagLayout());
        this.setContentPane(backgroundPanel);

        // Title Label
        titleLabel = new JLabel("Delete Customer");
        titleLabel.setFont(new Font("Serif", Font.BOLD, 26));
        titleLabel.setForeground(new Color(70, 130, 180)); // Steel Blue text
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // Customer ID Label
        IDLabel = new JLabel("Enter Customer ID:");
        IDLabel.setFont(new Font("SansSerif", Font.PLAIN, 16));
        IDLabel.setForeground(Color.DARK_GRAY);

        // Customer ID Text Field
        IDTextField = new JTextField();
        styleTextField(IDTextField);

        // Buttons
        deleteButton = new JButton("Delete");
        styleButton(deleteButton, new Color(135, 206, 250)); // Light Sky Blue
        backButton = new JButton("Back");
        styleButton(backButton, new Color(176, 224, 230)); // Powder Blue

        // Add hover effects to buttons
        addHoverEffect(deleteButton, new Color(173, 216, 230), new Color(135, 206, 250)); // Lighter hover
        addHoverEffect(backButton, new Color(224, 255, 255), new Color(176, 224, 230)); // Lighter hover

        // Layout manager for central components
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Adding components to the panel
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        backgroundPanel.add(titleLabel, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        backgroundPanel.add(IDLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        backgroundPanel.add(IDTextField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        backgroundPanel.add(deleteButton, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        backgroundPanel.add(backButton, gbc);

        // Add action listeners
        deleteButton.addActionListener(this);
        backButton.addActionListener(this);

        // Make frame visible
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
        if (e.getSource() == deleteButton) {
            AdminOperations ao = new AdminOperations();
            String ID = IDTextField.getText();

            boolean found = ao.removeCustomer(ID);

            if (found) {
                JOptionPane.showMessageDialog(this, "Customer deleted successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Customer not found.");
            }
        } else if (e.getSource() == backButton) {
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
        new DeleteCustomer();
    }
}
