package ASimulatorSystem;

import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import javax.swing.*;

public class BalanceEquiry extends JFrame implements ActionListener {

    JLabel l1;
    JButton b1;
    String pin;

    BalanceEquiry(String pin) {

        this.pin = pin;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("ASimulatorSystem/icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1000, 1180, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);

        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 960, 1080);
        add(image);

        l1 = new JLabel();
        l1.setForeground(Color.WHITE);
        l1.setFont(new Font("System", Font.BOLD, 16));

        b1 = new JButton("BACK");

        setLayout(null);

        int balance = 0;

        try {

            Conn c1 = new Conn();

            ResultSet rs = c1.s.executeQuery("select * from bank where pin = '"+pin+"'");

            while(rs.next()) {

                String type = rs.getString("type");

                if(type.equals("Deposit")) {

                    balance += Integer.parseInt(rs.getString("amount"));

                } else if(type.equals("Withdrawl")) {

                    balance -= Integer.parseInt(rs.getString("amount"));
                }
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        l1.setText("Your Current Account Balance is Rs " + balance);

        l1.setBounds(190, 350, 400, 35);
        image.add(l1);

        b1.setBounds(390, 633, 150, 35);
        image.add(b1);

        b1.addActionListener(this);

        setSize(960, 1080);
        setLocation(500, 0);
        setUndecorated(true);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        setVisible(false);
        new Transactions(pin).setVisible(true);
    }

    public static void main(String[] args) {

        new BalanceEquiry("").setVisible(true);
    }
}