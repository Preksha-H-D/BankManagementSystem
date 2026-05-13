package ASimulatorSystem;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class MiniStatement extends JFrame implements ActionListener {

    JButton b1;
    JLabel l1;

    MiniStatement(String pin) {

        super("Mini Statement");

        getContentPane().setBackground(Color.WHITE);

        setSize(400, 700);
        setLocation(20, 20);
        setLayout(null);

        l1 = new JLabel();
        l1.setBounds(20, 140, 350, 400);
        add(l1);

        JLabel l2 = new JLabel("Indian Bank");
        l2.setBounds(150, 20, 100, 20);
        add(l2);

        JLabel l3 = new JLabel();
        l3.setBounds(20, 80, 350, 20);
        add(l3);

        JLabel l4 = new JLabel();
        l4.setBounds(20, 560, 300, 20);
        add(l4);

        try {

            Conn c = new Conn();

            ResultSet rs = c.s.executeQuery(
                "select * from login where pin = '" + pin + "'"
            );

            while (rs.next()) {

                String card = rs.getString("cardnumber");

                l3.setText(
                    "Card Number: "
                    + card.substring(0, 4)
                    + "XXXXXXXX"
                    + card.substring(12)
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        try {

            int balance = 0;

            Conn c1 = new Conn();

            ResultSet rs = c1.s.executeQuery(
                "select * from bank where pin = '" + pin + "'"
            );

            String text = "<html>";

            while (rs.next()) {

                text += rs.getString("date")
                        + "&nbsp;&nbsp;&nbsp;"
                        + rs.getString("type")
                        + "&nbsp;&nbsp;&nbsp;"
                        + rs.getString("amount")
                        + "<br><br>";

                if (rs.getString("type").equals("Deposit")) {

                    balance += Integer.parseInt(rs.getString("amount"));

                } else {

                    balance -= Integer.parseInt(rs.getString("amount"));
                }
            }

            text += "</html>";

            l1.setText(text);

            l4.setText("Your Total Balance is Rs " + balance);

        } catch (Exception e) {

            e.printStackTrace();
        }

        b1 = new JButton("Exit");
        b1.setBounds(20, 620, 100, 25);
        b1.addActionListener(this);
        add(b1);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        setVisible(false);
    }

    public static void main(String[] args) {

        new MiniStatement("").setVisible(true);
    }
}