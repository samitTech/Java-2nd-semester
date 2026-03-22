import java.awt.*;
import javax.swing.*;
public class KmToMilesConverter {
public static void main(String[] args) {
        JFrame frame = new JFrame("Distance Converter - Km to Miles");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null); 
        JLabel kmLabel = new JLabel("Kilometers:");
        JTextField kmField = new JTextField(10);
        JButton convertButton = new JButton("Convert to Miles");
        JLabel resultLabel = new JLabel("Result: ");
        convertButton.addActionListener(e -> convertKilometersToMiles(kmField, resultLabel, frame));
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(kmLabel, gbc);
        gbc.gridx = 1;
        panel.add(kmField, gbc);
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(convertButton, gbc);
        gbc.gridy = 2;
        panel.add(resultLabel, gbc);
        frame.add(panel);
        frame.pack();
        frame.setVisible(true);
    }
    private static void convertKilometersToMiles(JTextField kmField, JLabel resultLabel, Component parentComponent) {
        try {
            double km = Double.parseDouble(kmField.getText().trim());
            double miles = km * 0.621371;
            resultLabel.setText(String.format("Result: %.4f miles", miles));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(parentComponent,
                    "Please enter a numeric value for kilometers.",
                    "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
    }
}