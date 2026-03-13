package HRMS_GUI;

import com.toedter.calendar.JMonthChooser;
import net.proteanit.sql.DbUtils;

import javax.swing.*;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class cancleBook extends JFrame implements ActionListener {

    JScrollPane sp1;
    JTable tb1;
    JButton back,cancel;
    JTextField roomNo;
    String RoomNo;

    cancleBook () {
        setSize(1100,600);

        back = new JButton("Back");
        back.setBounds(30,30,120,40);
        back.setFont(new Font("Monospaced",Font.BOLD,16));
        back.setContentAreaFilled(false);
        back.setForeground(Color.MAGENTA);
        back.addActionListener(this);
        add(back);

        cancel= new JButton("Cancel");
        cancel.setBounds(520,430,120,40);
        cancel.setFont(new Font("Monospaced",Font.BOLD,16));
        cancel.setBackground(Color.cyan);
        cancel.addActionListener(this);
        add(cancel);


        sp1 = new JScrollPane();
        sp1.setBounds(30,100,1020,300);
        add(sp1);

        tb1 = new JTable();
        tb1.setFont(new Font ("Monospaced",Font.BOLD,14));
        tb1.setBackground(Color.cyan);
        tb1.setRowHeight(60);
        sp1.setViewportView(tb1);

        JLabel CR = new JLabel("Choose Room No");
        CR.setBounds(40,420,260,60);
        CR.setFont(new Font("Monospaced",Font.BOLD,24));
        add(CR);


        roomNo = new JTextField();
        roomNo.setBounds(300,430,200,40);
        roomNo.setFont(new Font("Monospaced",Font.BOLD,22));
        roomNo.setBackground(Color.cyan);
        roomNo.setOpaque(false);
        add(roomNo);



        showroom();

        JTableHeader th1 = tb1.getTableHeader();
        th1.setFont(new Font("Monospaced",Font.BOLD,18));
        th1.setBackground(Color.MAGENTA);
        th1.setForeground(Color.white);



        setLayout(null);
        setLocationRelativeTo(null);
        setVisible(true);

    }

    void showroom (){
        conn c = new conn();
        String query = "select RoomNo , Name , IDNo , Contact , Mail , Roomtype from rooms where status = 'booked';";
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
            new dashboard();
        }
        if (ae.getSource()==cancel){
            conn c = new conn();
            String RoomNo = this.roomNo.getText();
            String query = "update rooms set status = 'na' , name = 'na' , idNo = 'na' , contact = 'na' , mail = 'na' where roomNo = '"+RoomNo+"' ";


            try{
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"CANCELED");

            }catch (Exception e){
                System.out.println(e);
                JOptionPane.showMessageDialog(null, "Some error occurs");
            }
        }
    }


    public static void main(String[] args) {
        new cancleBook();
    }

}
