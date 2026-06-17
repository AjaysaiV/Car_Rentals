import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class CustomerOperations {

    private final  ArrayList<Customer> collectionCustomers;
    private final File f;

    public CustomerOperations() {
        this.f = new File("Customers.ser");
        collectionCustomers = new ArrayList<>();
    }

    // Make a booking (swapped with Show Profile functionality)
    public String makeBookings(String ID) {
        StringBuilder details = new StringBuilder();
        ObjectInputStream oo = null;

        try {
            oo = new ObjectInputStream(new FileInputStream(f));
            while (true) {
                try {
                    Customer s = (Customer) oo.readObject();
                    if (s.getID().equals(ID)) {
                        details.append("Booking for customer: ").append(s.toString());
                        // Add the booking logic here (e.g., create a booking record)
                        break;
                    }
                } catch (EOFException e) {
                    break;  // End of file reached, stop reading
                }
            }
        } catch (ClassNotFoundException | IOException e) {
        } finally {
            try {
                if (oo != null) {
                    oo.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return details.toString(); // Booking info returned
    }

    // Get Profile Info by ID (swapped with MakeBookings functionality)
    public String getProfileInfo(String ID) {
        StringBuilder details = new StringBuilder();
        ObjectInputStream oo = null;

        try {
            oo = new ObjectInputStream(new FileInputStream(f));
            while (true) {
                try {
                    Customer s = (Customer) oo.readObject();
                    if (s.getID().equals(ID)) {
                        details.append(s.toString());
                        break;
                    }
                } catch (EOFException e) {
                    break;  // End of file reached, stop reading
                }
            }
        } catch (ClassNotFoundException | IOException e) {
        } finally {
            try {
                if (oo != null) {
                    oo.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return details.toString(); // Profile info returned
    }

    // Change Password
    public boolean changePassword(String ID, String password) {
        boolean found = false;
        ObjectInputStream oo = null;

        try {
            oo = new ObjectInputStream(new FileInputStream(f));

            // Read all customers and store in the collection
            while (true) {
                try {
                    Customer k = (Customer) oo.readObject();
                    collectionCustomers.add(k);
                } catch (EOFException e) {
                    break;  // End of file reached, stop reading
                }
            }
        } catch (ClassNotFoundException | IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (oo != null) {
                    oo.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        // Update password for the customer with the given ID
        for (Customer customer : collectionCustomers) {
            if (customer.getID().equals(ID)) {
                found = true;
                customer.setPassword(password);
                break;
            }
        }

        // Write updated customers back to the file
        ObjectOutputStream oos = null;
        try {
            oos = new ObjectOutputStream(new FileOutputStream(f));
            for (Customer customer : collectionCustomers) {
                oos.writeObject(customer);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) {
                    oos.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return found;
    }

    // Update Email
    public boolean updateEmail(String ID, String email) {
        boolean found = false;
        ObjectInputStream oo = null;

        try {
            oo = new ObjectInputStream(new FileInputStream(f));

            // Read all customers and store in the collection
            while (true) {
                try {
                    Customer k = (Customer) oo.readObject();
                    collectionCustomers.add(k);
                } catch (EOFException e) {
                    break;  // End of file reached, stop reading
                }
            }
        } catch (ClassNotFoundException | IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (oo != null) {
                    oo.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        // Update email for the customer with the given ID
        for (Customer customer : collectionCustomers) {
            if (customer.getID().equals(ID)) {
                found = true;
                customer.setEmail(email);
                break;
            }
        }

        // Write updated customers back to the file
        ObjectOutputStream oos = null;
        try {
            oos = new ObjectOutputStream(new FileOutputStream(f));
            for (Customer customer : collectionCustomers) {
                oos.writeObject(customer);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) {
                    oos.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return found;
    }

    // Check if credentials match
    public boolean credentialsFound(String ID, String password) {
        boolean found = false;
        ObjectInputStream oo = null;

        try {
            oo = new ObjectInputStream(new FileInputStream(f));

            while (true) {
                try {
                    Customer s = (Customer) oo.readObject();
                    if (s.getID().equalsIgnoreCase(ID) && s.getPassword().equalsIgnoreCase(password)) {
                        return true;
                    }
                } catch (EOFException e) {
                    break;  // End of file reached, stop reading
                }
            }
        } catch (ClassNotFoundException | IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (oo != null) {
                    oo.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return found;
    }
}
