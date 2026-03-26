import javax.swing.*;
import java.awt.event.*;

public class CalculatorGUI extends JFrame implements ActionListener {

    JLabel l1, l2, l3;
    JTextField t1, t2, t3;
    JButton b1, b2, b3, b4;

    CalculatorGUI() {

        setTitle("Simple Calculator");
        setSize(400,300);
        setLayout(null);

        l1 = new JLabel("Enter First Number");
        l1.setBounds(50,30,150,30);
        add(l1);

        t1 = new JTextField();
        t1.setBounds(200,30,100,30);
        add(t1);

        l2 = new JLabel("Enter Second Number");
        l2.setBounds(50,80,150,30);
        add(l2);

        t2 = new JTextField();
        t2.setBounds(200,80,100,30);
        add(t2);

        l3 = new JLabel("Result");
        l3.setBounds(50,130,150,30);
        add(l3);

        t3 = new JTextField();
        t3.setBounds(200,130,100,30);
        t3.setEditable(false);
        add(t3);

        b1 = new JButton("Add");
        b1.setBounds(30,190,80,30);
        add(b1);

        b2 = new JButton("Sub");
        b2.setBounds(120,190,80,30);
        add(b2);

        b3 = new JButton("Multiply");
        b3.setBounds(210,190,90,30);
        add(b3);

        b4 = new JButton("Reset");
        b4.setBounds(310,190,80,30);
        add(b4);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if(e.getSource()==b4) {
            t1.setText("");
            t2.setText("");
            t3.setText("");
            return;
        }

        int a = Integer.parseInt(t1.getText());
        int b = Integer.parseInt(t2.getText());
        int result = 0;

        if(e.getSource()==b1)
            result = a + b;
        else if(e.getSource()==b2)
            result = a - b;
        else if(e.getSource()==b3)
            result = a * b;

        t3.setText(String.valueOf(result));
    }

    public static void main(String[] args) {
        new CalculatorGUI();
    }
}
