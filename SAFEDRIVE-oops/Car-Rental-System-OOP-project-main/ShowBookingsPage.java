import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class ShowBookingsPage extends JFrame implements ActionListener {
    private final JButton addBookingButton, backButton;
    private final JTable bookingsTable;
    private final JScrollPane scrollPane;

    // Data model to hold the booking information (starts empty)
    private final DefaultTableModel model;
    private final String ID;

    // Constructor accepting customer ID
    public ShowBookingsPage(String ID) {
        super("Show Bookings");
        this.ID = ID;
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Column names for the table
        String[] columnNames = {"Customer Name", "Car", "Pick-up Date", "Return Date"};

        // Creating an empty table model (no bookings initially)
        model = new DefaultTableModel(null, columnNames);
        bookingsTable = new JTable(model);
        bookingsTable.setFont(new Font("Serif", Font.PLAIN, 18));
        bookingsTable.setRowHeight(25);

        // Make the table scrollable
        scrollPane = new JScrollPane(bookingsTable);
        add(scrollPane, BorderLayout.CENTER);

        // Add buttons panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.LIGHT_GRAY);

        // Add Booking button
        addBookingButton = new JButton("Add Booking");
        addBookingButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        addBookingButton.setBackground(new Color(70, 130, 180)); // Light Steel Blue button
        addBookingButton.setForeground(Color.WHITE);
        addBookingButton.addActionListener(this);
        buttonPanel.add(addBookingButton);

        // Back button
        backButton = new JButton("Back");
        backButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        backButton.setBackground(new Color(169, 169, 169)); // Grey button
        backButton.setForeground(Color.WHITE);
        backButton.addActionListener(this);
        buttonPanel.add(backButton);

        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    // Method to dynamically add bookings to the table
    public void addBookingToTable(String customerName, String car, String pickUpDate, String returnDate) {
        // Add a new row to the table with the booking details
        model.addRow(new Object[]{customerName, car, pickUpDate, returnDate});
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addBookingButton) {
            // Open the BookingPage and pass the ShowBookingsPage reference
            new BookingPage(this); // Pass the current instance of ShowBookingsPage
        } else if (e.getSource() == backButton) {
            // Navigate back to CustomerPage
            dispose();
            new CustomerPage(ID);
        }
    }

    public static void main(String[] args) {
        new ShowBookingsPage("12345"); // Open ShowBookingsPage first
    }
}
