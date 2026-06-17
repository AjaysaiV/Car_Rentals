import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerDateModel;

public class BookingPage extends JFrame implements ActionListener {
    private final JLabel heading, carLabel, pickUpLabel, returnDateLabel, nameLabel, emailLabel;
    private final JComboBox<String> carComboBox;
    private final JTextField nameField, emailField;
    private final JSpinner pickUpDateSpinner, returnDateSpinner;
    private final JButton bookButton, cancelButton;
    private final ShowBookingsPage showBookingsPage; // Optional reference to ShowBookingsPage
    private final String customerID;

    // Constructor accepting ShowBookingsPage object
    public BookingPage(ShowBookingsPage showBookingsPage) {
        this(showBookingsPage, null); // Delegate to primary constructor
    }

    // Constructor accepting customer ID (without ShowBookingsPage)
    public BookingPage(String customerID) {
        this(null, customerID); // Delegate to primary constructor
    }

    // Primary Constructor
    private BookingPage(ShowBookingsPage showBookingsPage, String customerID) {
        super("Car Rental - Book a Car");
        this.showBookingsPage = showBookingsPage;
        this.customerID = customerID;

        setSize(500, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        // Heading
        heading = new JLabel("Book Your Car");
        heading.setBounds(180, 20, 200, 30);
        heading.setFont(new Font("Serif", Font.BOLD, 24));
        add(heading);

        // Car selection
        carLabel = new JLabel("Select Car:");
        carLabel.setBounds(50, 80, 150, 30);
        carLabel.setFont(new Font("Serif", Font.PLAIN, 18));
        add(carLabel);

        carComboBox = new JComboBox<>(new String[]{"Toyota Corolla", "Honda Civic", "Ford Mustang", "BMW 3 Series"});
        carComboBox.setBounds(200, 80, 200, 30);
        add(carComboBox);

        // Pick-up date
        pickUpLabel = new JLabel("Pick-up Date:");
        pickUpLabel.setBounds(50, 130, 150, 30);
        pickUpLabel.setFont(new Font("Serif", Font.PLAIN, 18));
        add(pickUpLabel);

        pickUpDateSpinner = new JSpinner(new SpinnerDateModel());
        pickUpDateSpinner.setBounds(200, 130, 200, 30);
        JSpinner.DateEditor pickUpEditor = new JSpinner.DateEditor(pickUpDateSpinner, "yyyy-MM-dd");
        pickUpDateSpinner.setEditor(pickUpEditor);
        add(pickUpDateSpinner);

        // Return date
        returnDateLabel = new JLabel("Return Date:");
        returnDateLabel.setBounds(50, 180, 150, 30);
        returnDateLabel.setFont(new Font("Serif", Font.PLAIN, 18));
        add(returnDateLabel);

        returnDateSpinner = new JSpinner(new SpinnerDateModel());
        returnDateSpinner.setBounds(200, 180, 200, 30);
        JSpinner.DateEditor returnEditor = new JSpinner.DateEditor(returnDateSpinner, "yyyy-MM-dd");
        returnDateSpinner.setEditor(returnEditor);
        add(returnDateSpinner);

        // Customer details
        nameLabel = new JLabel("Full Name:");
        nameLabel.setBounds(50, 230, 150, 30);
        nameLabel.setFont(new Font("Serif", Font.PLAIN, 18));
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(200, 230, 200, 30);
        add(nameField);

        emailLabel = new JLabel("Email:");
        emailLabel.setBounds(50, 280, 150, 30);
        emailLabel.setFont(new Font("Serif", Font.PLAIN, 18));
        add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(200, 280, 200, 30);
        add(emailField);

        // Buttons
        bookButton = new JButton("Book Now");
        bookButton.setBounds(50, 350, 150, 50);
        bookButton.setFont(new Font("SansSerif", Font.BOLD, 18));
        bookButton.setBackground(new Color(0, 204, 0));
        bookButton.setForeground(Color.WHITE);
        bookButton.addActionListener(this);
        add(bookButton);

        cancelButton = new JButton("Cancel");
        cancelButton.setBounds(250, 350, 150, 50);
        cancelButton.setFont(new Font("SansSerif", Font.BOLD, 18));
        cancelButton.setBackground(new Color(204, 0, 0));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.addActionListener(this);
        add(cancelButton);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == bookButton) {
            String selectedCar = (String) carComboBox.getSelectedItem();
            String pickUpDate = pickUpDateSpinner.getValue().toString();
            String returnDate = returnDateSpinner.getValue().toString();
            String name = nameField.getText();
            String email = emailField.getText();

            if (name.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Booking Successful!\nCar: " + selectedCar, "Success", JOptionPane.INFORMATION_MESSAGE);

                if (showBookingsPage != null) {
                    showBookingsPage.addBookingToTable(name, selectedCar, pickUpDate, returnDate);
                }

                dispose();
            }
        } else if (e.getSource() == cancelButton) {
            dispose();
        }
    }
}
