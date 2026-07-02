import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegistrationForm extends JFrame {
    
    // UI Components
    private JTextField txtName;
    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JButton btnRegister;

    public RegistrationForm() {
        // 1. Setup Frame properties
        setTitle("Simple Registration Form");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centers the window
        
        // 2. Use a Grid Layout (Rows, Columns, Horizontal Gap, Vertical Gap)
        setLayout(new GridLayout(4, 2, 10, 10));

        // 3. Initialize and add components
        add(new JLabel(" Full Name:"));
        txtName = new JTextField();
        add(txtName);

        add(new JLabel(" Email:"));
        txtEmail = new JTextField();
        add(txtEmail);

        add(new JLabel(" Password:"));
        txtPassword = new JPasswordField();
        add(txtPassword);

        // Blank label to skip a cell in the grid so the button sits on the right
        add(new JLabel("")); 
        btnRegister = new JButton("Register");
        add(btnRegister);

        // 4. Add Button Action Listener
        btnRegister.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleRegistration();
            }
        });
    }

    private void handleRegistration() {
        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        // Basic Validation
        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                    "All fields are required!", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Simulating saving the data
        JOptionPane.showMessageDialog(this, 
                "Registration Successful!\nWelcome, " + name, 
                "Success", 
                JOptionPane.INFORMATION_MESSAGE);
        
        // Clear fields after success
        txtName.setText("");
        txtEmail.setText("");
        txtPassword.setText("");
    }

    public static void main(String[] args) {
        // Run the GUI on the Event Dispatch Thread (Swing standard practice)
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new RegistrationForm().setVisible(true);
            }
        });
    }
}
