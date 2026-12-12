package bank.management.system;

import jdk.jshell.execution.Util;

import javax.swing.*;
import java.awt.*;
import java.util.*;

public class SignupOne extends JFrame {

    SignupOne()
    {
        setLayout(null);

        Random ran = new Random();
        long random = Math.abs(ran.nextLong()%9000L + 1000L);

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

        JLabel fname = new JLabel("Father's Name:");
        fname.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        fname.setForeground(new Color(33, 37, 41));
        fname.setBounds(100, 188, 220, 30);
        add(fname);

        JLabel dob = new JLabel("Date of Birth:");
        dob.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        dob.setForeground(new Color(33, 37, 41));
        dob.setBounds(100, 236, 220, 30);
        add(dob);

        JLabel gender = new JLabel("Gender:");
        gender.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        gender.setForeground(new Color(33, 37, 41));
        gender.setBounds(100, 284, 220, 30);
        add(gender);

        JLabel email = new JLabel("Email Address:");
        email.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        email.setForeground(new Color(33, 37, 41));
        email.setBounds(100, 332, 220, 30);
        add(email);

        JLabel marital = new JLabel("Marital Status:");
        marital.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        marital.setForeground(new Color(33, 37, 41));
        marital.setBounds(100, 380, 220, 30);
        add(marital);

        JLabel address = new JLabel("Address:");
        address.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        address.setForeground(new Color(33, 37, 41));
        address.setBounds(100, 428, 220, 30);
        add(address);

        JLabel city = new JLabel("City:");
        city.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        city.setForeground(new Color(33, 37, 41));
        city.setBounds(100, 476, 220, 30);
        add(city);

        JLabel state = new JLabel("State:");
        state.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        state.setForeground(new Color(33, 37, 41));
        state.setBounds(100, 524, 220, 30);
        add(state);

        JLabel con = new JLabel("Country:");
        con.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        con.setForeground(new Color(33, 37, 41));
        con.setBounds(100, 572, 220, 30);
        add(con);

        JLabel pincode = new JLabel("Pincode:");
        pincode.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        pincode.setForeground(new Color(33, 37, 41));
        pincode.setBounds(100, 620, 220, 30);
        add(pincode);

        getContentPane().setBackground(Color.WHITE);

        setSize(850,800);
        setLocation(350,10);
        setVisible(true);
    }

    public static void main(String[] args)
    {
         new SignupOne();
    }
}
