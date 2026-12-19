package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.awt.event.*;


public class SignupTwo extends JFrame implements ActionListener {

    long random;
    JTextField pan , adhar;
    JComboBox religion_c,category_c,inc_c,edu_c,ocu_c;
    JButton next;
    JRadioButton syes,sno,eyes,eno;
    String formno;

    SignupTwo(String formno)
    {
        setVisible(true);
        setLayout(null);

        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE : 2");

        JLabel adddetails = new JLabel("Page 2 : Additional details");
        adddetails.setFont(new Font(Font.DIALOG, Font.BOLD, 22));
        adddetails.setForeground(new Color(245, 124, 0));
        adddetails.setHorizontalAlignment(SwingConstants.CENTER);
        adddetails.setBounds(0, 50, 850, 30);
        add(adddetails);

        JLabel name = new JLabel("Religion");
        name.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        name.setForeground(new Color(33, 37, 41));
        name.setBounds(100, 140, 220, 30);
        add(name);

        String[] valR = {"HINDU" , "MUSLIM" , "SIKH" , "CHRISTIAN" , "OTHER"};
        religion_c = new JComboBox<String>(valR);
        religion_c.setBounds(300 , 140 , 400 , 40);
        add(religion_c);

        JLabel fname = new JLabel("Category");
        fname.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        fname.setBounds(100, 188, 220, 30);
        fname.setForeground(new Color(33, 37, 41));

        add(fname);

        String[] cat = {"GENERAL","OBC","SC","ST","OTHER"};
        category_c = new JComboBox<String>(cat);
        category_c.setBounds(300 , 188 , 400 , 40);
        add(category_c);

        JLabel dob = new JLabel("Income:");
        dob.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        dob.setForeground(new Color(33, 37, 41));
        dob.setBounds(100, 236, 220, 30);
        add(dob);

        String[] inc = {"NULL" , "<1,50,000" , "<2,50,000" , "<5,00,000" , "UPTO 10,00,000"};
        inc_c = new JComboBox<String>(inc);
        inc_c.setBounds(300,236,250,40);
        add(inc_c);

        JLabel gender = new JLabel("Educational");
        gender.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        gender.setForeground(new Color(33, 37, 41));
        gender.setBounds(100, 284, 220, 30);
        add(gender);

        JLabel email = new JLabel("Qualification:");
        email.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        email.setForeground(new Color(33, 37, 41));
        email.setBounds(100, 310, 220, 30);
        add(email);

        String[] edu = {"NOT-Graduate" , "Graduate" , "POST-Graduate"  , "Doctorate" , "Others"};
        edu_c = new JComboBox<String>(edu);
        edu_c.setBounds(300, 295 , 250 , 40);
        add(edu_c);

        JLabel marital = new JLabel("Occupation:");
        marital.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        marital.setForeground(new Color(33, 37, 41));
        marital.setBounds(100, 380, 220, 30);
        add(marital);

        String[] ocu = {"Salaried" , "Self-Employed" , "Business"  , "Student" , "Retired" , "Others"};
        ocu_c = new JComboBox<String>(ocu);
        ocu_c.setBounds(300, 380 , 250 , 40);
        add(ocu_c);

        JLabel address = new JLabel("PAN_NO:");
        address.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        address.setForeground(new Color(33, 37, 41));
        address.setBounds(100, 428, 220, 30);
        add(address);

        pan = new JTextField();
        pan.setFont(new Font(Font.DIALOG, Font.PLAIN, 18));
        pan.setBounds(300 , 428 , 400 , 30);
        add(pan);

        JLabel city = new JLabel("AADHAR_NO:");
        city.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        city.setForeground(new Color(33, 37, 41));
        city.setBounds(100, 476, 220, 30);
        add(city);

        adhar = new JTextField();
        adhar.setFont(new Font(Font.DIALOG, Font.PLAIN, 18));
        adhar.setBounds(300 , 476 , 400 , 30);
        add(adhar);

        JLabel state = new JLabel("Senior Citizen:");
        state.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        state.setForeground(new Color(33, 37, 41));
        state.setBounds(100, 524, 220, 30);
        add(state);


        syes = new JRadioButton("YES");
        syes.setBounds(300 , 524 , 150 , 30);
        add(syes);

        sno = new JRadioButton("NO");
        sno.setBounds(450 , 524 , 150 , 30);
        add(sno);

        ButtonGroup bg1 = new ButtonGroup();
        bg1.add(syes);
        bg1.add(sno);

        JLabel pincode = new JLabel("Existing account:");
        pincode.setFont(new Font(Font.DIALOG, Font.BOLD, 18));
        pincode.setForeground(new Color(33, 37, 41));
        pincode.setBounds(100, 570, 220, 30);
        add(pincode);

        eyes = new JRadioButton("YES");
        eyes.setBounds(300, 570, 150, 30);
        add(eyes);

        eno = new JRadioButton("NO");
        eno.setBounds(450, 570, 150, 30);
        add(eno);

        ButtonGroup bg2 = new ButtonGroup();
        bg2.add(eyes);
        bg2.add(eno);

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
        String religion = (String) religion_c.getSelectedItem();//gtetext = takes out val from textfield
        String category = (String) category_c.getSelectedItem();
        String income = (String) inc_c.getSelectedItem();
        String edu = (String) edu_c.getSelectedItem();
        String ocu = (String) ocu_c.getSelectedItem();

        String senior_cit = null;
        if (syes.isSelected())
            senior_cit = "YES";
        else if (sno.isSelected())    // <-- check female explicitly
            senior_cit = "NO";

        String exist_ac = null;
        if (eyes.isSelected())
            exist_ac = "YES";
        else if (eno.isSelected())
            exist_ac = "NO";

        String pan_s = pan.getText();
        String aadhar_s = adhar.getText();

//        //making hit in DB
//        try {
//            if (name.equals(""))
//                JOptionPane.showMessageDialog(null, "NAME required");
//            else if (fname.equals(""))
//                JOptionPane.showMessageDialog(null, "FATHER'S NAME required");
//            else if (dob.equals(""))
//                JOptionPane.showMessageDialog(null, "DATE OF BIRTH required");
//            else if (dateChooser.getDate() == null)   // text is there but it is not a valid date
//                JOptionPane.showMessageDialog(null, "DATE OF BIRTH is not a valid date");
//            else if (gender == null)
//                JOptionPane.showMessageDialog(null, "GENDER required");
//            else if (email.equals(""))
//                JOptionPane.showMessageDialog(null, "EMAIL required");
//            else if (marital == null)
//                JOptionPane.showMessageDialog(null, "MARITAL STATUS required");
//            else if (address.equals(""))
//                JOptionPane.showMessageDialog(null, "ADDRESS required");
//            else if (city.equals(""))
//                JOptionPane.showMessageDialog(null, "CITY required");
//            else if (state.equals(""))
//                JOptionPane.showMessageDialog(null, "STATE required");
//            else if (pin.equals(""))
//                JOptionPane.showMessageDialog(null, "PINCODE required");
//            else {
//                // all fields are filled -> DB insert + next page will go here later
//                Conn conn = new Conn();
//
//                //DML cmd
//                String query = "INSERT INTO signup VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
//                PreparedStatement ps = conn.c.prepareStatement(query);
//                ps.setString(1,formno);
//                ps.setString(2,name);
//                ps.setString(3,fname);
//                ps.setString(4,dob);
//                ps.setString(5, gender);
//                ps.setString(6, email);
//                ps.setString(7, marital);
//                ps.setString(8, address);
//                ps.setString(9, city);
//                ps.setString(10, pin);
//                ps.setString(11, state);
//
//                ps.executeUpdate();
//                ps.close();
//                conn.close();
//            }
//        }
//        catch (Exception a)
//        {
//            a.printStackTrace();
//            JOptionPane.showMessageDialog(null, "Error: " + a);
//        }

    }

    public static void main(String[] args)
    {
        new SignupTwo();
    }
}
