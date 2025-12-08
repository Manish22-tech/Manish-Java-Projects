import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class CalculatorSwing extends JFrame implements ActionListener {

    JTextField t1, t2, t3;
    JButton b1, b2, b3, b4;

    CalculatorSwing() {

        setTitle("Simple Calculator");
        setSize(400, 300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel l1 = new JLabel("First Number:");
        JLabel l2 = new JLabel("Second Number:");
        JLabel l3 = new JLabel("Result:");

        l1.setBounds(30, 30, 120, 30);
        l2.setBounds(30, 70, 120, 30);
        l3.setBounds(30, 110, 120, 30);

        t1 = new JTextField();
        t2 = new JTextField();
        t3 = new JTextField();

        t1.setBounds(160, 30, 150, 30);
        t2.setBounds(160, 70, 150, 30);
        t3.setBounds(160, 110, 150, 30);
        t3.setEditable(false);

        b1 = new JButton("Add");
        b2 = new JButton("Sub");
        b3 = new JButton("Mul");
        b4 = new JButton("Div");

        b1.setBounds(50, 170, 70, 30);
        b2.setBounds(130, 170, 70, 30);
        b3.setBounds(210, 170, 70, 30);
        b4.setBounds(290, 170, 70, 30);

        add(l1); add(l2); add(l3);
        add(t1); add(t2); add(t3);
        add(b1); add(b2); add(b3); add(b4);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        double a = Double.parseDouble(t1.getText());
        double b = Double.parseDouble(t2.getText());
        double result = 0;

        if (e.getSource() == b1)
            result = a + b;
        else if (e.getSource() == b2)
            result = a - b;
        else if (e.getSource() == b3)
            result = a * b;
        else if (e.getSource() == b4)
            result = a / b;

        t3.setText(String.valueOf(result));
    }

    public static void main(String[] args) {
        new CalculatorSwing();
    }
}
