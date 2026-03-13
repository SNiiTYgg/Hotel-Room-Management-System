package HRMS_GUI;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
// import java.sql.SQLException;

public class dashboard extends JFrame implements ActionListener {

    JButton book,cancel,show,back,close;
    JScrollPane emptyroompanel,bookRoomPanel;
    JTable emptyroom,bookRoom;
    int check;

    dashboard (){
        setSize(1000,600);

        Font font = new Font("monospaced",Font.BOLD,16);

        book = new JButton("MAKE BOOKING");
        book.setBounds(100,120,200,40);
        book.setFont(font);
        book.setContentAreaFilled(false);
        book.addActionListener(this);
        book.setBorderPainted(false);
        add(book);
        
        cancel = new JButton("CANCEL BOOKING");
        cancel.setBounds(100,180,200,40);
        cancel.setFont(font);
        cancel.setContentAreaFilled(false);
        cancel.setBorderPainted(false);
        cancel.addActionListener(this);
        add(cancel);


        show = new JButton("VIEW BOOKINGS");
        show.setBounds(100,240,200,40);
        show.setFont(font);
        show.setContentAreaFilled(false);
        show.setBorderPainted(false);
        show.addActionListener(this);
        add(show);

        back = new JButton("<-- BACK");
        back.setBounds(100,60,200,40);
        back.setFont(font);
        back.setContentAreaFilled(false);
        back.addActionListener(this);
        back.setBorderPainted(false);
        add(back);

        close = new JButton("EXIT --X--");
        close.setBounds(100,480,200,40);
        close.setFont(font);
        close.setContentAreaFilled(false);
        close.addActionListener(this);
        close.setBorderPainted(false);
        add(close);


        JLabel empty = new JLabel("EMPTY ROOMS");
        empty.setBounds(450,80,200,60);
        empty.setForeground(Color.WHITE);
        empty.setFont(new Font("monospaced",Font.ITALIC|Font.BOLD,22));
        // panel to store table
        emptyroompanel = new JScrollPane();
        emptyroompanel.setBounds(400,80,250,120);
        emptyroompanel.setBackground(Color.magenta);
        add(emptyroompanel);
        // table to show data from database
        emptyroom = new JTable();
        emptyroom.setFont(new Font ("Monospaced",Font.BOLD,14));
        emptyroom.setOpaque(false);
        emptyroom.setBackground(Color.magenta);
        emptyroom.setForeground(Color.white);
        emptyroom.setRowHeight(80);
        emptyroom.setFont(font);
        emptyroompanel.setViewportView(emptyroom);
        // table head
        JTableHeader emptyroomhead = emptyroom.getTableHeader();
        emptyroomhead.setFont(new Font("Monospaced",Font.BOLD,18));
        emptyroomhead.setBackground(Color.MAGENTA);
        emptyroomhead.setForeground(Color.white);
        add(empty);


        JLabel booked = new JLabel("BOOKED ROOMS");
        booked.setBounds(730,80,200,60);
        booked.setForeground(Color.WHITE);
        booked.setFont(new Font("monospaced",Font.ITALIC|Font.BOLD,22));
        // panel to store table
        bookRoomPanel = new JScrollPane();
        bookRoomPanel.setBounds(680,80,250,120);
        bookRoomPanel.setBackground(Color.magenta);
        add(bookRoomPanel);
        // table to show data from database
        bookRoom = new JTable();
        bookRoom.setFont(new Font ("Monospaced",Font.BOLD,14));
        bookRoom.setOpaque(false);
        bookRoom.setBackground(Color.magenta);
        bookRoom.setForeground(Color.white);
        bookRoom.setRowHeight(80);
        bookRoom.setFont(font);
        bookRoom.setAlignmentX(125);
        bookRoomPanel.setViewportView(bookRoom);
        // table head
        JTableHeader bookRoomHead = bookRoom.getTableHeader();
        bookRoomHead.setFont(new Font("Monospaced",Font.BOLD,18));
        bookRoomHead.setBackground(Color.MAGENTA);
        bookRoomHead.setForeground(Color.white);
        add(booked);
        
        JLabel chin = new JLabel("WAITING LIST");
        chin.setBounds(450,240,200,60);
        chin.setForeground(Color.WHITE);
        chin.setFont(new Font("monospaced",Font.ITALIC|Font.BOLD,22));
        add(chin);
        JLabel nowating = new JLabel("NO WAITING");
        nowating.setBounds(450,280,200,60);
        nowating.setForeground(Color.WHITE);
        nowating.setFont(new Font("monospaced",Font.ITALIC|Font.BOLD,22));
        add(nowating);
        
        JLabel stffcount = new JLabel("STAFF AVAILABLE");
        stffcount.setBounds(700,240,240,60);
        stffcount.setForeground(Color.WHITE);
        stffcount.setFont(new Font("monospaced",Font.ITALIC|Font.BOLD,22));
        add(stffcount);

        JLabel noinfo = new JLabel("N/A");
        noinfo.setBounds(700,280,240,60);
        noinfo.setForeground(Color.WHITE);
        noinfo.setFont(new Font("monospaced",Font.ITALIC|Font.BOLD,22));
        add(noinfo);


        ImageIcon i5 = new ImageIcon(ClassLoader.getSystemResource("HRMS_IMAGE/temp1.jpg"));
        JLabel tm1 = new JLabel(i5);
        tm1.setBounds(400,80,250,120);
        add(tm1);

        ImageIcon i6 = new ImageIcon(ClassLoader.getSystemResource("HRMS_IMAGE/temp1.jpg"));
        JLabel tm2 = new JLabel(i6);
        tm2.setBounds(680,80,250,120);
        add(tm2);
        
        ImageIcon i7 = new ImageIcon(ClassLoader.getSystemResource("HRMS_IMAGE/temp1.jpg"));
        JLabel tm3 = new JLabel(i7);
        tm3.setBounds(400,240,250,120);
        add(tm3);

        ImageIcon i8 = new ImageIcon(ClassLoader.getSystemResource("HRMS_IMAGE/temp1.jpg"));
        JLabel tm4 = new JLabel(i8);
        tm4.setBounds(680,240,250,120);
        add(tm4);

        

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("HRMS_IMAGE/blue-1.jpg"));
        JLabel l5 = new JLabel(i1);
        l5.setBounds(0,0,340,600);
        add(l5);

        ImageIcon i2 = new ImageIcon(ClassLoader.getSystemResource("HRMS_IMAGE/blog1.png"));
        JLabel l6 = new JLabel(i2);
        l6.setBounds(340,0,660,600);
        add(l6);

        // setUndecorated(true);
        setLayout(null);
        setLocationRelativeTo(null);
        setVisible(true);
        setTitle("Hotel Room Management System");

        showsummary ();
        checkRoom();
    }

    void showsummary () {
        conn c = new conn();
        String emptyRoomQ = "SELECT COUNT(status) AS 'EMPTY ROOMS' FROM hrms_db.rooms WHERE status = 'na';";
        String bookRoomQ = "SELECT COUNT(status) AS 'BOOKED ROOMS' FROM hrms_db.rooms WHERE status = 'booked';";
        try {
            ResultSet rs = c.s.executeQuery(emptyRoomQ);
            emptyroom.setModel(DbUtils.resultSetToTableModel(rs));
            ResultSet rs2 = c.s.executeQuery(bookRoomQ);
            bookRoom.setModel(DbUtils.resultSetToTableModel(rs2));



        } catch (Exception e) {
            System.out.println(e);
        }
    }
    void checkRoom (){
        conn c = new conn();
        String query = "select status from rooms where status  = 'na';";
        try{
            ResultSet rs = c.s.executeQuery(query);
            System.out.println(rs);
            if(!rs.next()){
                check = 1;
                System.out.printf("rs");
            }
            else {
                check=0;
            }
        }catch (Exception ee){
            System.out.println(ee);
        }

    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource()==back){
            setVisible(false);
            new homePage();
        } else if (ae.getSource()==book) {
            setVisible(false);
            if (check==0) {
                new detailsAdd();
                new avlRoom();
            } else {
                JOptionPane.showMessageDialog(null,"NO ROOMS AVAILABLE , SORRY FOR INCONVENIENCE  !😉");
                setVisible(false);
                new dashboard();
            }

        } else if (ae.getSource()==close) {
            setVisible(false);
            System.exit(0);
        }else if(ae.getSource()==show){
            new showBook();
        } else if (ae.getSource()==cancel) {
            new cancleBook();
        }

    }

    public static void main(String[] args) {
        new dashboard();
    }
}
