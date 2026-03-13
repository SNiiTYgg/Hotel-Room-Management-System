package HRMS_GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class guestDash extends JFrame implements ActionListener {

    JButton book, cancel, roomshow, back, close;
    JLabel hotel1, hotel2, hotel3, hotel4, hotel5, hotel6;
    private JLabel[] hotelImages;
    private int currentIndex = 0;
    private Timer slideshowTimer;

    public guestDash() {
        setSize(1000, 600);

        Font font = new Font("monospaced", Font.BOLD, 16);

        book = new JButton("MAKE BOOKING");
        book.setBounds(100, 120, 200, 40);
        book.setFont(font);
        book.setContentAreaFilled(false);
        book.addActionListener(this);
        book.setBorderPainted(false);
        add(book);

        cancel = new JButton("CANCEL BOOKING");
        cancel.setBounds(100, 180, 200, 40);
        cancel.setFont(font);
        cancel.setContentAreaFilled(false);
        cancel.setBorderPainted(false);
        add(cancel);

        roomshow = new JButton("VIEW BOOKINGS");
        roomshow.setBounds(100, 240, 200, 40);
        roomshow.setFont(font);
        roomshow.addActionListener(this);
        roomshow.setContentAreaFilled(false);
        roomshow.setBorderPainted(false);
        add(roomshow);

        back = new JButton("<-- BACK");
        back.setBounds(100, 60, 200, 40);
        back.setFont(font);
        back.setContentAreaFilled(false);
        back.addActionListener(this);
        back.setBorderPainted(false);
        add(back);

        close = new JButton("EXIT --X--");
        close.setBounds(100, 480, 200, 40);
        close.setFont(font);
        close.setContentAreaFilled(false);
        close.addActionListener(this);
        close.setBorderPainted(false);
        add(close);

        // Slideshow Images - 1 to 6
        ImageIcon i5 = new ImageIcon(ClassLoader.getSystemResource("HRMS_IMAGE/hotel1.jpg"));
        Image edit1 = i5.getImage().getScaledInstance(660, 600, Image.SCALE_DEFAULT);
        i5 = new ImageIcon(edit1);
        hotel1 = new JLabel(i5);
        hotel1.setBounds(340, 0, 660, 600);
        add(hotel1);

        ImageIcon i6 = new ImageIcon(ClassLoader.getSystemResource("HRMS_IMAGE/hotel2.jpg"));
        Image edit2 = i6.getImage().getScaledInstance(660, 600, Image.SCALE_DEFAULT);
        i6 = new ImageIcon(edit2);
        hotel2 = new JLabel(i6);
        hotel2.setBounds(340, 0, 660, 600);
        add(hotel2);
        hotel2.setVisible(false);

        ImageIcon i7 = new ImageIcon(ClassLoader.getSystemResource("HRMS_IMAGE/hotel3.jpg"));
        Image edit3 = i7.getImage().getScaledInstance(660, 600, Image.SCALE_DEFAULT);
        i7 = new ImageIcon(edit3);
        hotel3 = new JLabel(i7);
        hotel3.setBounds(340, 0, 660, 600);
        add(hotel3);
        hotel3.setVisible(false);

        ImageIcon i8 = new ImageIcon(ClassLoader.getSystemResource("HRMS_IMAGE/hotel4.jpg"));
        Image edit4 = i8.getImage().getScaledInstance(660, 600, Image.SCALE_DEFAULT);
        i8 = new ImageIcon(edit4);
        hotel4 = new JLabel(i8);
        hotel4.setBounds(340, 0, 660, 600);
        add(hotel4);
        hotel4.setVisible(false);

        ImageIcon i9 = new ImageIcon(ClassLoader.getSystemResource("HRMS_IMAGE/hotel5.jpg"));
        Image edit5 = i9.getImage().getScaledInstance(660, 600, Image.SCALE_DEFAULT);
        i9 = new ImageIcon(edit5);
        hotel5 = new JLabel(i9);
        hotel5.setBounds(340, 0, 660, 600);
        add(hotel5);
        hotel5.setVisible(false);

        ImageIcon i10 = new ImageIcon(ClassLoader.getSystemResource("HRMS_IMAGE/hotel6.jpg"));
        Image edit6 = i10.getImage().getScaledInstance(660, 600, Image.SCALE_DEFAULT);
        i10 = new ImageIcon(edit6);
        hotel6 = new JLabel(i10);
        hotel6.setBounds(340, 0, 660, 600);
        add(hotel6);
        hotel6.setVisible(false);

        hotelImages = new JLabel[] { hotel1, hotel2, hotel3, hotel4, hotel5, hotel6 };
        showImage(0);

        // Automatic slideshow - images change every 10 seconds
        slideshowTimer = new Timer(10000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                hotelImages[currentIndex].setVisible(false);
                currentIndex = (currentIndex + 1) % hotelImages.length;
                hotelImages[currentIndex].setVisible(true);
            }
        });
        slideshowTimer.start();

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("HRMS_IMAGE/blue-1.jpg"));
        JLabel l5 = new JLabel(i1);
        l5.setBounds(0, 0, 340, 600);
        add(l5);

        ImageIcon i2 = new ImageIcon(ClassLoader.getSystemResource("HRMS_IMAGE/blog1.png"));
        JLabel l6 = new JLabel(i2);
        l6.setBounds(340, 0, 660, 600);
        add(l6);

        setLayout(null);
        setLocationRelativeTo(null);
        setVisible(true);
        setTitle("Hotel Room Management System");
    }

    // Utility: show only one image label at a time
    private void showImage(int index) {
        for (int i = 0; i < hotelImages.length; i++) {
            hotelImages[i].setVisible(i == index);
        }
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == back) {
            setVisible(false);
            new homePage();
        } else if (ae.getSource() == book) {
            setVisible(false);
            new infoin();
        } else if (ae.getSource() == close) {
            setVisible(false);
            System.exit(0);
        } else if (ae.getSource() == roomshow) {
            setVisible(false);
            new showbookGuest();
        }
    }

    public static void main(String[] args) {
        new guestDash();
    }
}
