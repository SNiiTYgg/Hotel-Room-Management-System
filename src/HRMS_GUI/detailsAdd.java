package HRMS_GUI;


import com.toedter.calendar.JCalendar;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;

import static java.awt.Color.*;


public class detailsAdd extends JFrame implements ActionListener {

    JTextField name,phoneNo,addhar,mail,duration;
    JComboBox roomNo;
    JButton submit,back;
    JDateChooser bookd;



    Font font = new Font("Monospaced",Font.BOLD,18);
    detailsAdd(){
        setSize(600,680);

        JLabel l1 = new JLabel("Please fill the following details ");
        l1.setBounds(60,40,500,100);
        l1.setFont(new Font("Monospaced",Font.BOLD,24));
        l1.setForeground(Color.decode("#808080"));
        add(l1);

        JLabel l2 = new JLabel("Name");
        l2.setBounds(80,120,100,60);
        l2.setFont(font);
        add(l2);

        JLabel l4 = new JLabel("Contact Details");
        l4.setBounds(80,180,180,60);
        l4.setFont(font);
        add(l4);


        JLabel l8 = new JLabel("Room NO");
        l8.setBounds(80,240,140,60);
        l8.setFont(font);
        add(l8);

        JLabel l5 = new JLabel("Gov Id No");
        l5.setBounds(80,300,140,60);
        l5.setFont(font);
        add(l5);

        JLabel l9 = new JLabel("Date of Booking");
        l9.setBounds(80,360,180,60);
        l9.setFont(font);
        add(l9);
        
        JLabel l10 = new JLabel("Mail");
        l10.setBounds(80,420,180,60);
        l10.setFont(font);
        add(l10);

        JLabel l11 = new JLabel("Duration");
        l11.setBounds(80,480,180,60);
        l11.setFont(font);
        add(l11);
        
        
        name = new JTextField();
        name.setBounds(270,130,240,40);
        name.setFont(font);
        name.setOpaque(false);
        add(name);

        phoneNo = new JTextField();
        phoneNo.setBounds(270,190,240,40);
        phoneNo.setFont(font);
        phoneNo.setOpaque(false);
        add(phoneNo);

        addhar = new JTextField();
        addhar.setBounds(270,310,240,40);
        addhar.setFont(font);
        addhar.setOpaque(false);
        add(addhar);
        
        mail = new JTextField();
        mail.setBounds(270,430,240,40);
        mail.setFont(font);
        mail.setOpaque(false);
        add(mail);
        
        duration = new JTextField();
        duration.setBounds(270,490,240,40);
        duration.setFont(font);
        duration.setOpaque(false);
        add(duration);

        bookd = new JDateChooser();
        bookd.setBounds(270,370,240,40);
        bookd.setFont(font);
        bookd.setOpaque(false);
        add(bookd);

        String [] room = {"CHOOSE ROOM" , "2 x BED 104","FAMILY 103","SUIT 102","REGULAR 101"};


        roomNo = new JComboBox(room);
        roomNo.setBounds(270,250,240,40);
        roomNo.setFont(new Font("Monospaced",Font.BOLD,16));
        roomNo.setOpaque(false);
        add(roomNo);


        submit = new JButton("Submit");
        submit.setBounds(320,540,120,40);
        submit.setFont(font);
        submit.setForeground(black);
        submit.setBackground(white);
        submit.setContentAreaFilled(false);
        submit.addActionListener(this);
        submit.setBorderPainted(false);
        add(submit);

        back = new JButton("Back");
        back.setBounds(160,540,120,40);
        back.setFont(font);
        back.setBackground(white);
        back.setContentAreaFilled(false);
        back.setForeground(black);
        back.addActionListener(this);
        back.setBorderPainted(false);
        add(back);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("HRMS_IMAGE/bg12.jpg"));
        Image ed1 = i1.getImage().getScaledInstance(600,700,Image.SCALE_DEFAULT);
        i1 = new ImageIcon(ed1);
        JLabel imag = new JLabel(i1);
        imag.setBounds(0,0,600,700);
        add(imag);

        setLayout(null);
        setLocationRelativeTo(null);
        setVisible(true);
        setTitle("Hotel Room Management System");
    }

    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==submit){
            String name =this.name.getText();
            String phoneNo =this.phoneNo.getText();
            String mail=this.mail.getText();
            String addhar=this.addhar.getText();
            String duration=this.duration.getText();
            String roomNo = (String) this.roomNo.getSelectedItem();

            SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
            String bookd = dateFormat.format(this.bookd.getDate());
            String bookEd = "BOOKED";

           // System.out.println(name+phoneNo+mail+addhar+duration+bookd);;

            conn c = new conn();
            String query = "update rooms set Name = '"+name+"' , contact = '"+phoneNo+"' , mail = '"+mail+"' , idNo = '"+addhar+"' , duration = '"+duration+"' , bookingDate = '"+bookd+"' , status = '"+bookEd+"'  where roomtype = '"+roomNo+"' ";

            try{
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"Booking Successfull for Room"+roomNo+"" );
                setVisible(false);
                new dashboard();
            }catch (Exception out){
                System.out.println(out);
                JOptionPane.showMessageDialog(null,"Booking Fail Unable to connect server please contact local admin");
            }
        } else if (ae.getSource()==back) {
            setVisible(false);
            new dashboard();
        }
    }

    public static void main(String[] args) {

        new detailsAdd();
    }
}
