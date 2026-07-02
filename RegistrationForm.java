import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class RegistrationForm extends JFrame {
    
    // Mock Database to store registered users
    private ArrayList<User> userDatabase = new ArrayList<>();

    // UI Components for Registration
    private JTextField txtId;
    private JTextField txtName;
    private JTextField txtEmail;
    private JButton btnRegister;

    // UI Components for Retrieval
    private JTextField txtSearchId;
    private JButton btnSearch;

    public RegistrationForm() {
        setTitle("Registration & Retrieval Form");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 
        
        // Using GridBagLayout for better structure with multiple sections
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // --- REGISTRATION SECTION ---
        gbc.gridx = 0; gbc.gridy = 0;
        add(new JLabel("User ID:"), gbc);
        gbc.gridx = 1;
        txtId = new JTextField(15);
        add(txtId, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        add(new JLabel("Full Name:"), gbc);
        gbc.gridx = 1;
        txtName = new JTextField(15);
        add(txtName, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        txtEmail = new JTextField(15);
        add(txtEmail, gbc);

        gbc.gridx = 1; gbc.gridy = 3;
        btnRegister = new JButton("Register User");
        add(btnRegister, gbc);

        // --- SEPARATOR LINE ---
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        add(new JSeparator(JSeparator.HORIZONTAL), gbc);

        // --- RETRIEVAL SECTION ---
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 5;
        add(new JLabel("Enter ID to Find:"), gbc);
        gbc.gridx = 1;
        txtSearchId = new JTextField(15);
        add(txtSearchId, gbc);

        gbc.gridx = 1; gbc.gridy = 6;
        btnSearch = new JButton("Retrieve User");
        add(btnSearch, gbc);

        // --- BUTTON ACTIONS ---
        
        // Register Button Action
        btnRegister.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleRegistration();
            }
        });

        // Search/Retrieve Button Action
        btnSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleRetrieval();
            }
        });
    }

    private void handleRegistration() {
        String id = txtId.getText().trim();
        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim();

        if (id.isEmpty() || name.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Check if ID already exists
        for (User u : userDatabase) {
            if (u.getId().equalsIgnoreCase(id)) {
                JOptionPane.showMessageDialog(this, "User ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        // Save to temporary list
        User newUser = new User(id, name, email);
        userDatabase.add(newUser);

        JOptionPane.showMessageDialog(this, "User Registered Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        
        // Clear input fields
        txtId.setText("");
        txtName.setText("");
        txtEmail.setText("");
    }

    private void handleRetrieval() {
        String searchId = txtSearchId.getText().trim();

        if (searchId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter an ID to search.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Search the ArrayList for the user matching the ID
        for (User u : userDatabase) {
            if (u.getId().equalsIgnoreCase(searchId)) {
                String details = "User Found!\n\n" +
                                 "ID: " + u.getId() + "\n" +
                                 "Name: " + u.getName() + "\n" +
                                 "Email: " + u.getEmail();
                JOptionPane.showMessageDialog(this, details, "User Details", JOptionPane.INFORMATION_MESSAGE);
                txtSearchId.setText("");
                return; // Exit method once found
            }
        }

        // If loop completes without returning, user wasn't found
        JOptionPane.showMessageDialog(this, "User with ID '" + searchId + "' not found.", "Not Found", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new RegistrationForm().setVisible(true);
            }
        });
    }
}
