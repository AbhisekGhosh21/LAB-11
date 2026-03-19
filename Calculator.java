import javax.swing.*;
import java.awt.event.*;

public class Calculator implements ActionListener {

    JFrame f;
    JTextField t;

    String num1 = "", num2 = "", operator = "";

    Calculator() {
        f = new JFrame("Calculator");

        t = new JTextField();
        t.setBounds(30, 40, 240, 30);

        String buttons[] = {
                "7","8","9","/",
                "4","5","6","*",
                "1","2","3","-",
                "0","C","=","+"
        };

        int x = 30, y = 100;

        for (int i = 0; i < 16; i++) {
            JButton b = new JButton(buttons[i]);
            b.setBounds(x, y, 50, 40);
            b.addActionListener(this);
            f.add(b);

            x += 60;
            if ((i + 1) % 4 == 0) {
                x = 30;
                y += 50;
            }
        }

        f.add(t);
        f.setSize(320, 350);
        f.setLayout(null);
        f.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String s = e.getActionCommand();

        if (s.charAt(0) >= '0' && s.charAt(0) <= '9') {
            t.setText(t.getText() + s);
        }

        else if (s.equals("C")) {
            t.setText("");
            num1 = num2 = operator = "";
        }

        else if (s.equals("=")) {
            int a = Integer.parseInt(num1);
            int b = Integer.parseInt(num2);
            int result = 0;

            if (operator.equals("+")) result = a + b;
            if (operator.equals("-")) result = a - b;
            if (operator.equals("*")) result = a * b;
            if (operator.equals("/")) result = a / b;

            t.setText(String.valueOf(result));
        }

        else { // Operator
            operator = s;
            num1 = t.getText();
            t.setText("");
        }

        if (!operator.equals("") && !s.equals("=") && !s.equals("C")
                && !(s.charAt(0) >= '0' && s.charAt(0) <= '9')) {
            // store second number
            num2 = t.getText();
        }

        if (!operator.equals("") && s.charAt(0) >= '0' && s.charAt(0) <= '9') {
            num2 = t.getText();
        }
    }

    public static void main(String[] args) {
        new Calculator();
    }
}