import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginUI extends JFrame {

    private JTextField emailField;
    private JPasswordField passwordField;

    public LoginUI() {

        setTitle("Login - Mental Health App");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // center screen

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(10, 10, 10, 10);

        // Title
        JLabel title = new JLabel("Mental Health Assessment");
        title.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(title, gbc);

        gbc.gridwidth = 1;

        // Email
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Email:"), gbc);

        gbc.gridx = 1;
        emailField = new JTextField(15);
        add(emailField, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        passwordField = new JPasswordField(15);
        add(passwordField, gbc);

        // Login Button
        JButton loginBtn = new JButton("Login");
        gbc.gridx = 0;
        gbc.gridy = 3;
        add(loginBtn, gbc);

        // Register Button
        JButton registerBtn = new JButton("Register");
        gbc.gridx = 1;
        add(registerBtn, gbc);

        // Login Action
        loginBtn.addActionListener(e -> handleLogin());

        // Register Action
        registerBtn.addActionListener(e -> {
            new RegisterUI();
            dispose();
        });

        setVisible(true);
    }

    private void handleLogin() {

        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        if (email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        int userId = UserService.loginUser(email, password);

        if (userId != -1) {
            JOptionPane.showMessageDialog(this, "Login successful!");

            new DashboardUI(userId);
            dispose();

        } else {
            JOptionPane.showMessageDialog(this, "Invalid credentials!");
        }
    }
}
