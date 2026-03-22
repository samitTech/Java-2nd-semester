import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class CurrencyConverter extends JFrame implements ActionListener {
    JTextField inputField;
    JLabel inrLabel, usdLabel;
    JButton convertButton;

    public CurrencyConverter() {
        setTitle("Currency Converter");
        setSize(300, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(7, 1));

        JLabel inputLabel = new JLabel("Enter amount in NPR:");
        add(inputLabel);

        inputField = new JTextField();
        add(inputField);

        inrLabel = new JLabel("Amount in INR:");
        add(inrLabel);

        usdLabel = new JLabel("Amount in USD:");
        add(usdLabel);

        convertButton = new JButton("Convert");
        convertButton.addActionListener(this);
        add(convertButton);

        setVisible(true);
    }
    public void actionPerformed(ActionEvent e) {
        try {
            double npr = Double.parseDouble(inputField.getText());

            double inrRate = 0.63; 
            double usdRate = 0.0075; 

            double inr = npr * inrRate;
            double usd = npr * usdRate;

            inrLabel.setText("Amount in INR: " + String.format("%.2f", inr));
            usdLabel.setText("Amount in USD: " + String.format("%.2f", usd));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number");
        }
    }

    public static void main(String[] args) {
        new CurrencyConverter();
    }
}
