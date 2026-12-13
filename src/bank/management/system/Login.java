package bank.management.system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
//we want a frame to appear when we create a new obj of a class so the code will be in constructor

public class Login extends JFrame implements ActionListener // help build pages/frames
{

    JButton login,clear,signup;
    JTextField cardtext;
    JPasswordField pintext;
    Login()
    {
        setTitle("AUTOMATED TELLER MACHINE");

        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));
        Image i2 = i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel label = new JLabel(i3);
        label.setBounds(70,10, 100 , 100);
        add(label);

        JLabel text = new JLabel("WELCOME TO ATM");
        text.setFont(new Font("Osward" , Font.BOLD , 38));
        text.setBounds(200 , 40 , 400 , 40);
        add(text);

        JLabel cardno = new JLabel("Card NO:");
        cardno.setFont(new Font("Osward" , Font.BOLD , 38));
        cardno.setBounds(140 , 180 , 400 , 40);
        add(cardno);

        cardtext = new JTextField();
        cardtext.setBounds(320 , 189 , 250 , 30);
        cardtext.setFont(new Font("raleway" , Font.BOLD , 28));
        add(cardtext);

        JLabel pin = new JLabel("PIN:");
        pin.setFont(new Font("Osward" , Font.BOLD , 38));
        pin.setBounds(240 , 250 , 400 , 40);
        add(pin);

        pintext = new JPasswordField();
        pintext.setBounds(320 , 260 , 250 , 30);
        pintext.setFont(new Font("raleway" , Font.BOLD , 28));
        add(pintext);


        login  = new JButton("SIGN IN");
        login.setBounds(300,350,100,30);
        add(login);
        login.addActionListener(this);

        clear  = new JButton("CLEAR");
        clear.setBounds(410,350,100,30);
        add(clear);
        clear.addActionListener(this);

        signup  = new JButton("SIGN UP");
        signup.setBounds(360,390,100,30);
        add(signup);
        signup.addActionListener(this);

        getContentPane().setBackground(Color.WHITE);

        setSize(800,480);
        setVisible(true);
        setLocation(350,200);
    }

    public void actionPerformed(ActionEvent var1)
    {
        if(var1.getSource() == clear)
        {
            cardtext.setText("");
            pintext.setText("");
        }

        else if(var1.getSource() == login)
        {}

        else if(var1.getSource() == signup)
        {
            setVisible(false);
            new SignupOne().setVisible(true);
        }
    }


    public static void main(String[] args)
    {
        new Login();

    }
}