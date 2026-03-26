import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ColorListGUI extends JFrame implements ActionListener {

    JList<String> list;
    JButton btn;
    JPanel panel;

    ColorListGUI() {

        setTitle("Color Selector");
        setSize(400,300);
        setLayout(null);

        String colors[] = {"Red", "Green", "Blue", "Yellow"};

        list = new JList<>(colors);
        list.setBounds(30,30,100,80);
        add(list);

        btn = new JButton("Change Color");
        btn.setBounds(30,130,130,30);
        btn.addActionListener(this);
        add(btn);

        panel = new JPanel();
        panel.setBounds(180,30,150,150);
        panel.setBackground(Color.WHITE);
        add(panel);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String selected = list.getSelectedValue();

        if(selected.equals("Red"))
            panel.setBackground(Color.RED);
        else if(selected.equals("Green"))
            panel.setBackground(Color.GREEN);
        else if(selected.equals("Blue"))
            panel.setBackground(Color.BLUE);
        else if(selected.equals("Yellow"))
            panel.setBackground(Color.YELLOW);
    }

    public static void main(String[] args) {
        new ColorListGUI();
    }
}