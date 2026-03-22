import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class Screen {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Screen::createAndShowGUI);
    }

    private static void createAndShowGUI() {
        JFrame frame = new JFrame("Login Screen");

        JLabel userLabel = new JLabel("Username:");
        JTextField usernameField = new JTextField(15);

        JLabel passLabel = new JLabel("Password:");
        JPasswordField passwordField = new JPasswordField(15);

        JButton loginButton = new JButton("Login");

        loginButton.addActionListener(e -> {
            String username = usernameField.getText();
            char[] passwordChars = passwordField.getPassword();

            if (username.isEmpty() || passwordChars.length == 0) {
                JOptionPane.showMessageDialog(frame, "Please enter both username and password.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String password = new String(passwordChars);
            // Clear password chars for security
            Arrays.fill(passwordChars, ' ');

            JOptionPane.showMessageDialog(frame,
                    "Values Entered:\nUsername: " + username + "\nPassword: " + password);
        });

        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(userLabel);
        panel.add(usernameField);
        panel.add(passLabel);
        panel.add(passwordField);
        panel.add(new JLabel()); // placeholder
        panel.add(loginButton);

        frame.add(panel);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
