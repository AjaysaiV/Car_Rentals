import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class AddCustomer extends JFrame implements ActionListener {
    private JLabel lID, lpassword, lFirstName, lSecondName, lEmail, lPhoneNumber,
            lDayForRent, lBookingID, lCarName, lCarColour, lRegNo;

    private JTextField tID, tpassword, tFirstName, tSecondName, tEmail, tPhoneNumber,
            tDayForRent, tBookingID, tCarName, tCarColour, tRegNo;

    private JButton Add, Back;

    public AddCustomer() {
        super("Add Customer");
        this.setSize(600, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new GridLayout(13, 2));

        // Set gradient background using a custom panel
        GradientPanel gradientPanel = new GradientPanel();
        gradientPanel.setLayout(new GridLayout(13, 2));
        this.setContentPane(gradientPanel);

        // Create and style labels
        Font labelFont = new Font("Arial", Font.BOLD, 14);
        lID = createLabel("Customer ID:", labelFont);
        lpassword = createLabel("Password:", labelFont);
        lFirstName = createLabel("First Name:", labelFont);
        lSecondName = createLabel("Second Name:", labelFont);
        lEmail = createLabel("Email:", labelFont);
        lPhoneNumber = createLabel("Phone Number:", labelFont);
        lBookingID = createLabel("Booking ID:", labelFont);
        lDayForRent = createLabel("Days For Rent:", labelFont);
        lCarName = createLabel("Car Name:", labelFont);
        lCarColour = createLabel("Car Colour:", labelFont);
        lRegNo = createLabel("Car Reg No:", labelFont);

        // Create text fields
        tID = new JTextField();
        tpassword = new JTextField();
        tFirstName = new JTextField();
        tSecondName = new JTextField();
        tEmail = new JTextField();
        tPhoneNumber = new JTextField();
        tBookingID = new JTextField();
        tDayForRent = new JTextField();
        tCarName = new JTextField();
        tCarColour = new JTextField();
        tRegNo = new JTextField();

        Font fieldFont = new Font("Arial", Font.PLAIN, 12);
        styleTextField(tID, fieldFont);
        styleTextField(tpassword, fieldFont);
        styleTextField(tFirstName, fieldFont);
        styleTextField(tSecondName, fieldFont);
        styleTextField(tEmail, fieldFont);
        styleTextField(tPhoneNumber, fieldFont);
        styleTextField(tBookingID, fieldFont);
        styleTextField(tDayForRent, fieldFont);
        styleTextField(tCarName, fieldFont);
        styleTextField(tCarColour, fieldFont);
        styleTextField(tRegNo, fieldFont);

        // Create and style buttons with new colors and smaller sizes
        Add = createButton("Add", new Color(119, 136, 153)); // DodgerBlue for Add button
        Back = createButton("Back", new Color(119, 136, 153)); // LightSlateGray for Back button

        // Reduce button size
        Add.setPreferredSize(new Dimension(120, 40));  // Smaller size for Add button
        Back.setPreferredSize(new Dimension(120, 40));  // Smaller size for Back button

        // Add components to the panel
        gradientPanel.add(lID);
        gradientPanel.add(tID);
        gradientPanel.add(lpassword);
        gradientPanel.add(tpassword);
        gradientPanel.add(lFirstName);
        gradientPanel.add(tFirstName);
        gradientPanel.add(lSecondName);
        gradientPanel.add(tSecondName);
        gradientPanel.add(lEmail);
        gradientPanel.add(tEmail);
        gradientPanel.add(lPhoneNumber);
        gradientPanel.add(tPhoneNumber);
        gradientPanel.add(lBookingID);
        gradientPanel.add(tBookingID);
        gradientPanel.add(lDayForRent);
        gradientPanel.add(tDayForRent);
        gradientPanel.add(lCarName);
        gradientPanel.add(tCarName);
        gradientPanel.add(lCarColour);
        gradientPanel.add(tCarColour);
        gradientPanel.add(lRegNo);
        gradientPanel.add(tRegNo);
        gradientPanel.add(Add);
        gradientPanel.add(Back);

        // Add action listeners
        Add.addActionListener(this);
        Back.addActionListener(this);

        this.setVisible(true);
    }

    private JLabel createLabel(String text, Font font) {
        JLabel label = new JLabel(text);
        label.setFont(font);
        label.setForeground(new Color(70, 70, 70)); // Dark grey
        return label;
    }

    private void styleTextField(JTextField textField, Font font) {
        textField.setFont(font);
        textField.setForeground(new Color(50, 50, 50));
        textField.setBackground(new Color(245, 245, 245)); // Light grey
        textField.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
    }

    private JButton createButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        return button;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == Add) {
            // Check if all fields are filled
            String password = tpassword.getText();
            String firstName = tFirstName.getText();
            String secondName = tSecondName.getText();
            String ID = tID.getText();
            String email = tEmail.getText();
            String phoneNumber = tPhoneNumber.getText();
            String BookingID = tBookingID.getText();
            String DayForRent = tDayForRent.getText();
            String CarName = tCarName.getText();
            String CarColour = tCarColour.getText();
            String carRegNO = tRegNo.getText();
            AdminOperations a = new AdminOperations();

            // Check for empty fields
            if (ID.equals("") || password.equals("") || firstName.equals("") || secondName.equals("") || email.equals("") || phoneNumber.equals("") || DayForRent.equals("") || CarName.equals("") || CarColour.equals("") || carRegNO.equals("") || BookingID.equals("")) {
                JOptionPane.showMessageDialog(this, "Kindly Fill all text fields to add the Customer");
            } else if (a.IDExists(ID)) {
                JOptionPane.showMessageDialog(this, "This ID already exists!");
            } else {
                Customer h = new Customer();
                AdminOperations ao = new AdminOperations();
                ao.addCustomer(h);
                JOptionPane.showMessageDialog(this, "Customer Added Successfully");
            }
        } else if (e.getSource() == Back) {
            dispose();
            new Admin();
        }
    }

    // Gradient background panel
    class GradientPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            GradientPaint gradient = new GradientPaint(0, 0, new Color(255, 228, 225), getWidth(), getHeight(), new Color(135, 206, 235)); // Light Coral to Sky Blue
            g2d.setPaint(gradient);
            g2d.fillRect(0, 0, getWidth(), getHeight());
        }
    }

    public static void main(String[] args) {
        new AddCustomer();
    }
}
