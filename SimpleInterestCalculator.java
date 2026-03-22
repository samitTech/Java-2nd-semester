import java.awt.*;
import javax.swing.*;

public class SimpleInterestCalculator {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Simple Interest Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        // Input labels and fields
        JLabel principalLabel = new JLabel("Principal:");
        JTextField principalField = new JTextField(10);

        JLabel rateLabel = new JLabel("Rate (%):");
        JTextField rateField = new JTextField(10);

        JLabel timeLabel = new JLabel("Time (years):");
        JTextField timeField = new JTextField(10);

        JLabel interestLabel = new JLabel("Simple Interest: ");
        JButton calculateButton = new JButton("Calculate Interest");

        // Action listener for calculation
        calculateButton.addActionListener(e -> {
            try {
                double principal = Double.parseDouble(principalField.getText());
                double rate = Double.parseDouble(rateField.getText());
                double time = Double.parseDouble(timeField.getText());
                double interest = (principal * rate * time) / 100;

                interestLabel.setText("Simple Interest: " + String.format("%.2f", interest));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame,
                        "Please enter valid numeric values for all fields.",
                        "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Layout using GridBagLayout
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(principalLabel, gbc);
        gbc.gridx = 1;
        panel.add(principalField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(rateLabel, gbc);
        gbc.gridx = 1;
        panel.add(rateField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(timeLabel, gbc);
        gbc.gridx = 1;
        panel.add(timeField, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(calculateButton, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(interestLabel, gbc);

        frame.add(panel);
        frame.pack();
        frame.setVisible(true);
    }
}
