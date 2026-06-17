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

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class UpdateCustomer extends JFrame implements ActionListener {

    private JLabel lID, CarNo, CarReg;
    private JTextField tID, CarNoText, CarRegText;
    private JButton update, back;

    public UpdateCustomer() {
        super("Update Customer Car");
        this.setSize(600, 400);
        this.setLocationRelativeTo(null); // Center the window
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set background panel with gradient
        LightPanel backgroundPanel = new LightPanel();
        backgroundPanel.setLayout(new GridBagLayout());
        this.setContentPane(backgroundPanel);

        // Initialize components
        lID = new JLabel("Customer ID");
        CarNo = new JLabel("Car Name");
        CarReg = new JLabel("Car Registration");

        tID = new JTextField();
        CarNoText = new JTextField();
        CarRegText = new JTextField();

        update = new JButton("Update");
        back = new JButton("Back");

        // Style buttons and fields
        styleButton(update, new Color(135, 206, 250)); // Light Sky Blue
        styleButton(back, new Color(176, 224, 230)); // Powder Blue
        styleTextField(tID);
        styleTextField(CarNoText);
        styleTextField(CarRegText);

        // Layout manager
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        backgroundPanel.add(lID, gbc);

        gbc.gridx = 1;
        backgroundPanel.add(tID, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        backgroundPanel.add(CarNo, gbc);

        gbc.gridx = 1;
        backgroundPanel.add(CarNoText, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        backgroundPanel.add(CarReg, gbc);

        gbc.gridx = 1;
        backgroundPanel.add(CarRegText, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        backgroundPanel.add(update, gbc);

        gbc.gridx = 1;
        backgroundPanel.add(back, gbc);

        // Add action listeners
        update.addActionListener(this);
        back.addActionListener(this);

        // Make frame visible
        this.setVisible(true);
    }

    // Style buttons
    private void styleButton(JButton button, Color color) {
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setBackground(color);
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(color.darker(), 2));
    }

    // Style text fields
    private void styleTextField(JTextField textField) {
        textField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        textField.setBackground(Color.WHITE);
        textField.setBorder(BorderFactory.createLineBorder(new Color(176, 224, 230), 2));
        textField.setPreferredSize(new Dimension(200, 30));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == update) {
            String ID = tID.getText();
            String CarNo = CarNoText.getText();
            String RegNo = CarRegText.getText();

            AdminOperations ao = new AdminOperations();
            boolean found = ao.updateCar(ID, CarNo, RegNo);

            if (found) {
                JOptionPane.showMessageDialog(null, "Car updated successfully.");
            } else {
                JOptionPane.showMessageDialog(null, "No such ID found.");
            }
        } else if (e.getSource() == back) {
            this.dispose();
            new Admin(); // Go back to Admin page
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
        new UpdateCustomer();
    }
}
