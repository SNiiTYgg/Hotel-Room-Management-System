package HRMS_GUI;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class avlRoom extends JFrame implements ActionListener {

    JScrollPane sp1;
    JTable tb1;
    JButton back;

    avlRoom () {
        setSize(500,500);
        JLabel l1 = new JLabel("Available Rooms");
        l1.setBounds(150,50,200,60);
        l1.setFont(new Font("Monospaced",Font.BOLD,18));
        add(l1);


        back = new JButton("Back");
        back.setBounds(30,30,120,40);
        back.setFont(new Font("Monospaced",Font.BOLD,16));
        back.setContentAreaFilled(false);
        back.setForeground(Color.MAGENTA);
        back.addActionListener(this);
        add(back);

        sp1 = new JScrollPane();
        sp1.setBounds(30,100,440,350);
        add(sp1);

        tb1 = new JTable();
        tb1.setFont(new Font ("Monospaced",Font.BOLD,14));
        tb1.setBackground(Color.cyan);
        tb1.setRowHeight(60);
        sp1.setViewportView(tb1);

        showroom();

        JTableHeader th1 = tb1.getTableHeader();
        th1.setFont(new Font("Monospaced",Font.BOLD,18));
        th1.setBackground(Color.MAGENTA);
        th1.setForeground(Color.white);



        setLayout(null);
      //  setLocationRelativeTo(100 , 100 );
        setVisible(true);
        setTitle("Hotel Room Management System");
    }

    void showroom (){
        conn c = new conn();
        String query = "select RoomNo , status , roomType from rooms where status  = 'na';";
        try{
            ResultSet rs = c.s.executeQuery(query);
            tb1.setModel(DbUtils.resultSetToTableModel(rs));

        }catch (Exception ee){
            System.out.println(ee);
        }

    }
    @Override
    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource()==back){
            setVisible(false);
        }
    }


    public static void main(String[] args) {
        new avlRoom();
    }

}
