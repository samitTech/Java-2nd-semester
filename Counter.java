import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Counter {
    public static void main(String[] args) {

        JFrame form = new JFrame("Counter");
        form.setSize(300, 200);
        form.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        form.setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        JPanel pnl1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel label = new JLabel("Input Value:");
        JTextField textField = new JTextField("0", 10);
        pnl1.add(label);
        pnl1.add(textField);

        JPanel pnl2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton buttonUp = new JButton("Up");
        JButton buttonDown = new JButton("Down");
        JButton buttonReset = new JButton("Reset");
        pnl2.add(buttonUp);
        pnl2.add(buttonDown);
        pnl2.add(buttonReset);

        JPanel pnl3 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel output = new JLabel("Output Value:");
        JTextField textField2 = new JTextField("0", 10);
        textField2.setEditable(false);
        pnl3.add(output);
        pnl3.add(textField2);

        mainPanel.add(pnl1);
        mainPanel.add(pnl2);
        mainPanel.add(pnl3);

        form.add(mainPanel);
        form.setVisible(true);

        buttonUp.addActionListener(e -> {
            try {
                int val = Integer.parseInt(textField.getText());
                val++;
                textField.setText(String.valueOf(val));
                textField2.setText(String.valueOf(val));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(form, "Please enter a valid integer.");
            }
        });

        buttonDown.addActionListener(e -> {
            try {
                int val = Integer.parseInt(textField.getText());
                val--;
                textField.setText(String.valueOf(val));
                textField2.setText(String.valueOf(val));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(form, "Please enter a valid integer.");
            }
        });

        buttonReset.addActionListener(e -> {
            textField.setText("0");
            textField2.setText("0");
        });
    }
}
