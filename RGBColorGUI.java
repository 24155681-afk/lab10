import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RGBColorGUI extends JFrame implements ActionListener {

    JLabel l1, l2, l3;
    JComboBox<Integer> cb1, cb2, cb3;
    JButton btn;
    JPanel panel;

    RGBColorGUI() {

        setTitle("RGB Color Selector");
        setSize(400,350);
        setLayout(null);

        l1 = new JLabel("Red");
        l1.setBounds(50,30,50,30);
        add(l1);

        l2 = new JLabel("Green");
        l2.setBounds(50,80,50,30);
        add(l2);

        l3 = new JLabel("Blue");
        l3.setBounds(50,130,50,30);
        add(l3);

        Integer values[] = new Integer[256];
        for(int i=0;i<256;i++)
            values[i] = i;

        cb1 = new JComboBox<>(values);
        cb1.setBounds(120,30,80,30);
        add(cb1);

        cb2 = new JComboBox<>(values);
        cb2.setBounds(120,80,80,30);
        add(cb2);

        cb3 = new JComboBox<>(values);
        cb3.setBounds(120,130,80,30);
        add(cb3);

        btn = new JButton("Show Output");
        btn.setBounds(90,180,130,30);
        btn.addActionListener(this);
        add(btn);

        panel = new JPanel();
        panel.setBounds(230,30,130,130);
        panel.setBackground(Color.WHITE);
        add(panel);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        int r = (int) cb1.getSelectedItem();
        int g = (int) cb2.getSelectedItem();
        int b = (int) cb3.getSelectedItem();

        Color c = new Color(r, g, b);
        panel.setBackground(c);
    }

    public static void main(String[] args) {
        new RGBColorGUI();
    }
}

