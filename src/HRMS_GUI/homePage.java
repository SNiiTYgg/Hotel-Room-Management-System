package HRMS_GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class homePage extends JFrame implements ActionListener {
    JButton loginB,guest,exit;
    homePage (){
        setSize(500,550);
        JLabel l1 = new JLabel("HOTEL ROOM MANAGEMENT SYSTEM");
        l1.setBounds(60,40,400,100);
        l1.setFont(new Font("monospaced",Font.BOLD , 23 ));
        l1.setForeground(Color.white);
        add(l1);

        loginB = new JButton("STAFF LOGIN");
        loginB.setBounds(140,240,200,50);
        loginB.setFont(new Font("monospaced",Font.BOLD , 20 ));
        loginB.addActionListener(this);
      //  loginB.setBackground(Color.YELLOW);
        loginB.setOpaque(false);
        loginB.setContentAreaFilled(false);
        loginB.setBorderPainted(false);
        loginB.setForeground(Color.red);
        add(loginB);
        
        guest = new JButton("GUEST OPTIONS");
        guest.setBounds(140,300,200,50);
        guest.setFont(new Font("monospaced",Font.BOLD , 20 ));
        guest.addActionListener(this);
        guest.setForeground(Color.red);
      //  guest.setBackground(Color.YELLOW);
        guest.setOpaque(false);
        guest.setContentAreaFilled(false);
        guest.setBorderPainted(false);
        add(guest);
        
        exit = new JButton("EXIT");
        exit.setBounds(140,360,200,50);
        exit.setFont(new Font("monospaced",Font.BOLD , 20 ));
        exit.addActionListener(this);
        exit.setForeground(Color.red);
      //  exit.setBackground(Color.YELLOW);
        exit.setOpaque(false);
        exit.setContentAreaFilled(false);
        exit.setBorderPainted(false);
        add(exit);
        
        

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("HRMS_IMAGE/blue-1.jpg"));
        JLabel l5 = new JLabel(i1);
        l5.setBounds(0,0,1390,796);
        add(l5);

      //  setUndecorated(true);
        setLayout(null);
        setLocationRelativeTo(null);
        setVisible(true);
        setTitle("Hotel Room Management System");
    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==loginB){
            new loginStaffPage();
            setVisible(false);
        } else if (ae.getSource()==guest) {
            setVisible(false);
            new guestDash();
        } else if (ae.getSource()==exit) {
            setVisible(false);
            System.exit(0);
        }
    }

    public static void main(String[] args) {

        new homePage();
    }
}
