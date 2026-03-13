package HRMS_GUI;

import com.mysql.cj.protocol.Resultset;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class loginStaffPage extends JFrame implements ActionListener {
    JButton submit,back;
    JTextField userName;
    JPasswordField password;

    loginStaffPage (){
        setSize(540,360);
        JLabel l1 = new JLabel("Username");
        l1.setBounds(140,60,150,100);
        l1.setFont(new Font("Sans Mono",Font.BOLD,18));
        l1.setForeground(Color.decode("#FFD700"));
      //  l1.setForeground(Color.decode("#fa05f6"));
        add(l1);
        
        JLabel l2 = new JLabel("Password");
        l2.setBounds(140,120,150,100);
        l2.setFont(new Font("Sans Mono",Font.BOLD,18));
        l2.setForeground(Color.decode("#FFD700"));
      //  l2.setForeground(Color.decode("#fa05f6"));
       // l2.setForeground(Color.cyan);
        add(l2);

        userName = new JFormattedTextField();
        userName.setBounds(260,90,150,40);
        userName.setFont(new Font("Sans Mono",Font.BOLD,18));
  //      userName.setBackground(Color.cyan);
        userName.setOpaque(false);
        userName.setForeground(Color.decode("#FFD700"));
        add(userName);

        password = new JPasswordField();
        password.setBounds(260,150,150,40);
        password.setFont(new Font("Sans Mono",Font.BOLD,18));
        password.setForeground(Color.decode("#FFD700"));
        password.setOpaque(false);
        add(password);


        submit = new JButton("LOG-IN");
        submit.setBounds(260,220,125,35);
        submit.setFont(new Font("Sans Mono",Font.BOLD,16));
        submit.setContentAreaFilled(false);
      //  submit.setBorderPainted(false);
        submit.setForeground(Color.decode("#FFD700"));
        submit.addActionListener(this);
        add(submit);

        back = new JButton("BACK");
        back.setBounds(120,220,125,35);
        back.setFont(new Font("Sans Mono",Font.BOLD,18));
      //  back.setBorderPainted(false);
        back.setContentAreaFilled(false);
        back.setForeground(Color.decode("#FFD700"));
    //    back.setBackground(Color.red);
        back.addActionListener(this);
        add(back);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("HRMS_IMAGE/log5.jpg"));
        JLabel bg = new JLabel(i1);
        bg.setBounds(0,0,540,360);
        add(bg);

        setLayout(null);
        setLocationRelativeTo(null);
        setVisible(true);
        setTitle("Hotel Room Management System");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        conn c = new conn();
        if(e.getSource()==submit){
            String username = this.userName.getText();
            String password = String.valueOf(this.password.getPassword());
            //   System.out.println(username+password);

            String query = "select username , password from login where username = '"+username+"' and password = '"+password+"' ";


            try{
                ResultSet rs = c.s.executeQuery(query);
                if(rs.next()){
                    JOptionPane.showMessageDialog(null,"Login Successful!!😉");
                    setVisible(false);
                    new dashboard();
                }else {
                    JOptionPane.showMessageDialog(null,"Please try again \nWith valid username & password!");
                }

            }catch (Exception ee ){
                System.out.println(ee);
            }

        } else if (e.getSource()==back) {
            new homePage();
            setVisible(false);
        }

    }

    public static void main(String[] args) {
        new loginStaffPage();
    }


}
