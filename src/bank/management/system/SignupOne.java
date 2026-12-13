package bank.management.system;

import jdk.jshell.execution.Util;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.jar.JarEntry;

import com.toedter.calendar.JDateChooser;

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

        JTextField nametext = new JTextField();
        nametext.setFont(new Font(Font.DIALOG, Font.PLAIN, 18));
        nametext.setBounds(300 , 140 , 400 , 30);
        add(nametext);

        JLabel fname = new JLabel("Father's Name:");
        fname.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        fname.setForeground(new Color(33, 37, 41));
        fname.setBounds(100, 188, 220, 30);
        add(fname);

        JTextField fnametext = new JTextField();
        fnametext.setFont(new Font(Font.DIALOG, Font.PLAIN, 18));
        fnametext.setBounds(300 , 188 , 400 , 30);
        add(fnametext);

        JLabel dob = new JLabel("Date of Birth:");
        dob.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        dob.setForeground(new Color(33, 37, 41));
        dob.setBounds(100, 236, 220, 30);
        add(dob);

        JDateChooser dateChooser= new JDateChooser();
        dateChooser.setBounds(300,236,250,30);
        dateChooser.setForeground(new Color(105,105,105));
        dateChooser.setFont(new Font(Font.DIALOG, Font.PLAIN, 18));
        add(dateChooser);

        JLabel gender = new JLabel("Gender:");
        gender.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        gender.setForeground(new Color(33, 37, 41));
        gender.setBounds(100, 284, 220, 30);
        add(gender);

        JRadioButton male = new JRadioButton("MALE");
        male.setBounds(300 , 284 , 100 , 30);
        add(male);

        JRadioButton female = new JRadioButton("FEMALE");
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

        JTextField emailtext = new JTextField();
        emailtext.setFont(new Font(Font.DIALOG, Font.PLAIN, 18));
        emailtext.setBounds(300 , 332 , 400 , 30);
        add(emailtext);

        JLabel marital = new JLabel("Marital Status:");
        marital.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        marital.setForeground(new Color(33, 37, 41));
        marital.setBounds(100, 380, 220, 30);
        add(marital);

        JRadioButton married = new JRadioButton("MARRIED");
        married.setBounds(300 , 380 , 100 , 30);
        add(married);

        JRadioButton unmarried = new JRadioButton("UNMARRIED");
        unmarried.setBounds(400 , 380 , 120 , 30);
        add(unmarried);

        JRadioButton other = new JRadioButton("OTHER");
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

        JTextField adrtext = new JTextField();
        adrtext.setFont(new Font(Font.DIALOG, Font.PLAIN, 18));
        adrtext.setBounds(300 , 428 , 400 , 30);
        add(adrtext);

        JLabel city = new JLabel("City:");
        city.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        city.setForeground(new Color(33, 37, 41));
        city.setBounds(100, 476, 220, 30);
        add(city);

        JTextField citytext = new JTextField();
        citytext.setFont(new Font(Font.DIALOG, Font.PLAIN, 18));
        citytext.setBounds(300 , 476 , 400 , 30);
        add(citytext);

        JLabel state = new JLabel("State:");
        state.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        state.setForeground(new Color(33, 37, 41));
        state.setBounds(100, 524, 220, 30);
        add(state);

        JTextField sttext = new JTextField();
        sttext.setFont(new Font(Font.DIALOG, Font.PLAIN, 18));
        sttext.setBounds(300 , 524 , 400 , 30);
        add(sttext);

        JLabel pincode = new JLabel("Pincode:");
        pincode.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        pincode.setForeground(new Color(33, 37, 41));
        pincode.setBounds(100, 570, 220, 30);
        add(pincode);

        JTextField pintext = new JTextField();
        pintext.setFont(new Font(Font.DIALOG, Font.PLAIN, 18));
        pintext.setBounds(300 , 570 , 400 , 30);
        add(pintext);

        JButton next = new JButton("NEXT");
        next.setFont(new Font(Font.DIALOG, Font.BOLD, 22));
        next.setBounds(600 , 650 , 100 , 40);
        add(next);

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
