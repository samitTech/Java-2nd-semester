import javax.swing.*;
import java.awt.*;  // Note: correct package is java.awt, not javax.awt

public class SwingExample {  // Class names should start with uppercase letter

    public static void main(String[] args) {  // 'String' should be capitalized

        JFrame frame = new JFrame("Swing Example");  // Variable names and class names fixed

        frame.setSize(350, 150);  // setSize (capital S)
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  // JFrame not Jframe

        frame.setLayout(new FlowLayout());  // FlowLayout spelling fixed

        JLabel label = new JLabel("Name");  // JLabel (capital L)
        JTextField textField = new JTextField(20);  // JTextField (capital F)
        JTextArea textArea = new JTextArea(5, 30);  // JTextArea (capital A)

        textArea.setLineWrap(true);  // Method names fixed: setLineWrap, setWrapStyleWord
        textArea.setWrapStyleWord(true);

        JButton button = new JButton("Submit");  // Capitalize "Submit"

        // Add components to the frame
        frame.add(label);
        frame.add(textField);
        frame.add(textArea);
        frame.add(button);

        frame.setVisible(true);
    }
}
