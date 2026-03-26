import javax.swing.*;

public class RegistrationForm extends JFrame {

    RegistrationForm() {

        setTitle("Registration Form");
        setSize(500,600);
        setLayout(null);

        // Image
        ImageIcon img = new ImageIcon("logo.png");
        JLabel imageLabel = new JLabel(img);
        imageLabel.setBounds(350,20,100,100);
        add(imageLabel);

        // Name
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50,50,100,30);
        add(nameLabel);

        JTextField nameText = new JTextField();
        nameText.setBounds(150,50,200,30);
        add(nameText);

        // Email
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(50,100,100,30);
        add(emailLabel);

        JTextField emailText = new JTextField();
        emailText.setBounds(150,100,200,30);
        add(emailText);

        // Address (TextArea)
        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setBounds(50,150,100,30);
        add(addressLabel);

        JTextArea addressArea = new JTextArea();
        addressArea.setBounds(150,150,200,60);
        add(addressArea);

        // Gender (Radio Buttons)
        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(50,230,100,30);
        add(genderLabel);

        JRadioButton male = new JRadioButton("Male");
        male.setBounds(150,230,70,30);

        JRadioButton female = new JRadioButton("Female");
        female.setBounds(230,230,80,30);

        ButtonGroup bg = new ButtonGroup();
        bg.add(male);
        bg.add(female);

        add(male);
        add(female);

        // Hobbies (Checkbox)
        JLabel hobbyLabel = new JLabel("Hobbies:");
        hobbyLabel.setBounds(50,280,100,30);
        add(hobbyLabel);

        JCheckBox reading = new JCheckBox("Reading");
        reading.setBounds(150,280,100,30);

        JCheckBox sports = new JCheckBox("Sports");
        sports.setBounds(250,280,100,30);

        add(reading);
        add(sports);

        // Button
        JButton submit = new JButton("Submit");
        submit.setBounds(150,350,100,30);
        add(submit);

        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new RegistrationForm();
    }
}