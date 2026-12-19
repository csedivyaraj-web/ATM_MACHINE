package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.PreparedStatement;
import java.util.*;
import java.awt.event.*;
import com.toedter.calendar.JDateChooser;

public class SignupOne extends JFrame implements ActionListener {

    long random;
    JTextField nametext , fnametext , emailtext , adrtext , citytext , sttext , pintext;
    JDateChooser dateChooser;
    JButton next;
    JRadioButton male,female,married,unmarried,other;

    SignupOne()
    {
        setLayout(null);

        Random ran = new Random();
        random = Math.abs(ran.nextLong()%9000L + 1000L);

        JLabel formno = new JLabel("APPLICATION FORM NO. " + random);
        formno.setFont(new Font(Font.DIALOG, Font.BOLD, 32));
        formno.setForeground(new Color(33, 37, 41));
        formno.setHorizontalAlignment(SwingConstants.CENTER);
        formno.setBounds(0, 20, 850, 40);
        add(formno);

        JLabel personaldetails = new JLabel("Page 1 : Personal Details");
        personaldetails.setFont(new Font(Font.DIALOG, Font.BOLD, 22));
        personaldetails.setForeground(new Color(245, 124, 0));
        personaldetails.setHorizontalAlignment(SwingConstants.CENTER);
        personaldetails.setBounds(0, 75, 850, 30);
        add(personaldetails);

        JLabel name = new JLabel("Name:");
        name.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        name.setForeground(new Color(33, 37, 41));
        name.setBounds(100, 140, 220, 30);
        add(name);

        nametext = new JTextField();
        nametext.setFont(new Font(Font.DIALOG, Font.PLAIN, 18));
        nametext.setBounds(300 , 140 , 400 , 30);
        add(nametext);

        JLabel fname = new JLabel("Father's Name:");
        fname.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        fname.setForeground(new Color(33, 37, 41));
        fname.setBounds(100, 188, 220, 30);
        add(fname);

        fnametext = new JTextField();
        fnametext.setFont(new Font(Font.DIALOG, Font.PLAIN, 18));
        fnametext.setBounds(300 , 188 , 400 , 30);
        add(fnametext);

        JLabel dob = new JLabel("Date of Birth:");
        dob.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        dob.setForeground(new Color(33, 37, 41));
        dob.setBounds(100, 236, 220, 30);
        add(dob);

        dateChooser= new JDateChooser();
        dateChooser.setBounds(300,236,250,30);
        dateChooser.setForeground(new Color(105,105,105));
        dateChooser.setFont(new Font(Font.DIALOG, Font.PLAIN, 18));
        add(dateChooser);

        JLabel gender = new JLabel("Gender:");
        gender.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        gender.setForeground(new Color(33, 37, 41));
        gender.setBounds(100, 284, 220, 30);
        add(gender);

        male = new JRadioButton("MALE");
        male.setBounds(300 , 284 , 100 , 30);
        add(male);

        female = new JRadioButton("FEMALE");
        female.setBounds(390 , 284 , 100 , 30);
        add(female);

        ButtonGroup bg = new ButtonGroup();
        bg.add(male);
        bg.add(female);

        JLabel email = new JLabel("Email Address:");
        email.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        email.setForeground(new Color(33, 37, 41));
        email.setBounds(100, 332, 220, 30);
        add(email);

        emailtext = new JTextField();
        emailtext.setFont(new Font(Font.DIALOG, Font.PLAIN, 18));
        emailtext.setBounds(300 , 332 , 400 , 30);
        add(emailtext);

        JLabel marital = new JLabel("Marital Status:");
        marital.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        marital.setForeground(new Color(33, 37, 41));
        marital.setBounds(100, 380, 220, 30);
        add(marital);

        married = new JRadioButton("MARRIED");
        married.setBounds(300 , 380 , 100 , 30);
        add(married);

        unmarried = new JRadioButton("UNMARRIED");
        unmarried.setBounds(400 , 380 , 120 , 30);
        add(unmarried);

        other = new JRadioButton("OTHER");
        other.setBounds(520, 380 , 100 , 30);
        add(other);

        ButtonGroup bg1 = new ButtonGroup();
        bg1.add(married);
        bg1.add(unmarried);
        bg1.add(other);


        JLabel address = new JLabel("Address:");
        address.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        address.setForeground(new Color(33, 37, 41));
        address.setBounds(100, 428, 220, 30);
        add(address);

        adrtext = new JTextField();
        adrtext.setFont(new Font(Font.DIALOG, Font.PLAIN, 18));
        adrtext.setBounds(300 , 428 , 400 , 30);
        add(adrtext);

        JLabel city = new JLabel("City:");
        city.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        city.setForeground(new Color(33, 37, 41));
        city.setBounds(100, 476, 220, 30);
        add(city);

        citytext = new JTextField();
        citytext.setFont(new Font(Font.DIALOG, Font.PLAIN, 18));
        citytext.setBounds(300 , 476 , 400 , 30);
        add(citytext);

        JLabel state = new JLabel("State:");
        state.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        state.setForeground(new Color(33, 37, 41));
        state.setBounds(100, 524, 220, 30);
        add(state);

        sttext = new JTextField();
        sttext.setFont(new Font(Font.DIALOG, Font.PLAIN, 18));
        sttext.setBounds(300 , 524 , 400 , 30);
        add(sttext);

        JLabel pincode = new JLabel("Pincode:");
        pincode.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        pincode.setForeground(new Color(33, 37, 41));
        pincode.setBounds(100, 570, 220, 30);
        add(pincode);

        pintext = new JTextField();
        pintext.setFont(new Font(Font.DIALOG, Font.PLAIN, 18));
        pintext.setBounds(300 , 570 , 400 , 30);
        add(pintext);

        next = new JButton("NEXT");
        next.setFont(new Font(Font.DIALOG, Font.BOLD, 22));
        next.setBounds(600 , 650 , 100 , 40);
        next.addActionListener(this);
        add(next);

        getContentPane().setBackground(Color.WHITE);

        setSize(850,800);
        setLocation(350,10);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e)
    {
        String formno = "" + random;//before every number, if you give an empty string and concat them, it converts into a string.
        String name = nametext.getText();//gtetext = takes out val from textfield
        String fname = fnametext.getText();
        String dob = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();

        String gender = null;
        if (male.isSelected())
            gender = "male";
        else if (female.isSelected())    // <-- check female explicitly
            gender = "female";

        String email = emailtext.getText();

        String marital = null;
        if (married.isSelected())
            marital = "married";
        else if (unmarried.isSelected())
            marital = "unmarried";
        else if (other.isSelected())     // <-- check other explicitly
            marital = "other";

        String address = adrtext.getText();
        String city = citytext.getText();
        String pin = pintext.getText();
        String state = sttext.getText();

        //making hit in DB
        try {
            if (name.equals(""))
                JOptionPane.showMessageDialog(null, "NAME required");
            else if (fname.equals(""))
                JOptionPane.showMessageDialog(null, "FATHER'S NAME required");
            else if (dob.equals(""))
                JOptionPane.showMessageDialog(null, "DATE OF BIRTH required");
            else if (dateChooser.getDate() == null)   // text is there but it is not a valid date
                JOptionPane.showMessageDialog(null, "DATE OF BIRTH is not a valid date");
            else if (gender == null)
                JOptionPane.showMessageDialog(null, "GENDER required");
            else if (email.equals(""))
                JOptionPane.showMessageDialog(null, "EMAIL required");
            else if (marital == null)
                JOptionPane.showMessageDialog(null, "MARITAL STATUS required");
            else if (address.equals(""))
                JOptionPane.showMessageDialog(null, "ADDRESS required");
            else if (city.equals(""))
                JOptionPane.showMessageDialog(null, "CITY required");
            else if (state.equals(""))
                JOptionPane.showMessageDialog(null, "STATE required");
            else if (pin.equals(""))
                JOptionPane.showMessageDialog(null, "PINCODE required");
            else {
                // all fields are filled -> DB insert + next page will go here later
                Conn conn = new Conn();

                //DML cmd
                String query = "INSERT INTO signup VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement ps = conn.c.prepareStatement(query);
                ps.setString(1,formno);
                ps.setString(2,name);
                ps.setString(3,fname);
                ps.setString(4,dob);
                ps.setString(5, gender);
                ps.setString(6, email);
                ps.setString(7, marital);
                ps.setString(8, address);
                ps.setString(9, city);
                ps.setString(10, pin);
                ps.setString(11, state);

                ps.executeUpdate();
                ps.close();
                conn.close();

                setVisible(false);
                new SignupTwo();
            }
        }
        catch (Exception a)
        {
            a.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error: " + a);
        }

    }

    public static void main(String[] args)
    {
         new SignupOne();
    }
}
